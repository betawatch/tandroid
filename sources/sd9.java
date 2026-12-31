// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sd9 extends qz6 implements ServiceConnection {
    public static final /* synthetic */ int K = 0;
    public md9 H;
    public boolean I;
    public s09 J;
    public final ComponentName r;
    public final od9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public sd9(Context context, ComponentName componentName) {
        super(context, new lh3((Object) componentName, (byte) 24));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new od9();
    }

    @Override // qz6
    public final oz6 c(String str) {
        if (str == null) {
            qf6.j("initialMemberRouteId cannot be null.");
            return null;
        }
        lq4 lq4Var = (lq4) this.n;
        if (lq4Var != null) {
            List list = lq4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((ty6) list.get(i)).d().equals(str)) {
                    qd9 qd9Var = new qd9(this, str);
                    this.w.add(qd9Var);
                    if (this.I) {
                        qd9Var.b(this.H);
                    }
                    r();
                    return qd9Var;
                }
            }
        }
        return null;
    }

    @Override // qz6
    public final pz6 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        qf6.j("routeId cannot be null");
        return null;
    }

    @Override // qz6
    public final pz6 e(String str, String str2) {
        if (str == null) {
            qf6.j("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return o(str, str2);
        }
        qf6.j("routeGroupId cannot be null");
        return null;
    }

    @Override // qz6
    public final void f(vy6 vy6Var) {
        if (this.I) {
            md9 md9Var = this.H;
            int i = md9Var.d;
            md9Var.d = i + 1;
            md9Var.b(10, i, 0, vy6Var != null ? vy6Var.a : null, null);
        }
        r();
    }

    public final void n() {
        if (this.y) {
            return;
        }
        Intent intent = new Intent("android.media.MediaRouteProviderService");
        intent.setComponent(this.r);
        try {
            this.y = this.a.bindService(intent, this, Build.VERSION.SDK_INT >= 29 ? 4097 : 1);
        } catch (SecurityException unused) {
        }
    }

    public final rd9 o(String str, String str2) {
        lq4 lq4Var = (lq4) this.n;
        if (lq4Var == null) {
            return null;
        }
        List list = lq4Var.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((ty6) list.get(i)).d().equals(str)) {
                rd9 rd9Var = new rd9(this, str, str2);
                this.w.add(rd9Var);
                if (this.I) {
                    rd9Var.b(this.H);
                }
                r();
                return rd9Var;
            }
        }
        return null;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.y) {
            p();
            Messenger messenger = iBinder != null ? new Messenger(iBinder) : null;
            if (messenger != null) {
                try {
                    if (messenger.getBinder() != null) {
                        md9 md9Var = new md9(this, messenger);
                        int i = md9Var.d;
                        md9Var.d = i + 1;
                        md9Var.h = i;
                        if (md9Var.b(1, i, 4, null, null)) {
                            try {
                                md9Var.a.getBinder().linkToDeath(md9Var, 0);
                                this.H = md9Var;
                                return;
                            } catch (RemoteException unused) {
                                md9Var.binderDied();
                                return;
                            }
                        }
                        return;
                    }
                } catch (NullPointerException unused2) {
                }
            }
            Log.e("MediaRouteProviderProxy", this + ": Service returned invalid messenger binder");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        p();
    }

    public final void p() {
        if (this.H != null) {
            g(null);
            this.I = false;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((nd9) arrayList.get(i)).c();
            }
            md9 md9Var = this.H;
            md9Var.b(2, 0, 0, null, null);
            md9Var.b.b.clear();
            md9Var.a.getBinder().unlinkToDeath(md9Var, 0);
            md9Var.r.s.post(new ld9(md9Var, (byte) 0));
            this.H = null;
        }
    }

    public final void q() {
        if (this.y) {
            this.y = false;
            p();
            try {
                this.a.unbindService(this);
            } catch (IllegalArgumentException e) {
                Log.e("MediaRouteProviderProxy", this + ": unbindService failed", e);
            }
        }
    }

    public final void r() {
        if (!this.x || (((vy6) this.h) == null && this.w.isEmpty())) {
            q();
        } else {
            n();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
