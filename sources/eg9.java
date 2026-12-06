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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class eg9 extends p07 implements ServiceConnection {
    public static final /* synthetic */ int H = 0;
    public yf9 E;
    public boolean F;
    public z58 G;
    public final ComponentName r;
    public final ag9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public eg9(Context context, ComponentName componentName) {
        super(context, new xu4((Object) componentName, (byte) 14));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new ag9();
    }

    @Override // p07
    public final n07 c(String str) {
        if (str == null) {
            eg6.i("initialMemberRouteId cannot be null.");
            return null;
        }
        jr4 jr4Var = (jr4) this.n;
        if (jr4Var != null) {
            List list = jr4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((sz6) list.get(i)).d().equals(str)) {
                    cg9 cg9Var = new cg9(this, str);
                    this.w.add(cg9Var);
                    if (this.F) {
                        cg9Var.b(this.E);
                    }
                    r();
                    return cg9Var;
                }
            }
        }
        return null;
    }

    @Override // p07
    public final o07 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        eg6.i("routeId cannot be null");
        return null;
    }

    @Override // p07
    public final o07 e(String str, String str2) {
        if (str == null) {
            eg6.i("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return o(str, str2);
        }
        eg6.i("routeGroupId cannot be null");
        return null;
    }

    @Override // p07
    public final void f(uz6 uz6Var) {
        if (this.F) {
            yf9 yf9Var = this.E;
            int i = yf9Var.d;
            yf9Var.d = i + 1;
            yf9Var.b(10, i, 0, uz6Var != null ? uz6Var.a : null, null);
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

    public final dg9 o(String str, String str2) {
        jr4 jr4Var = (jr4) this.n;
        if (jr4Var == null) {
            return null;
        }
        List list = jr4Var.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((sz6) list.get(i)).d().equals(str)) {
                dg9 dg9Var = new dg9(this, str, str2);
                this.w.add(dg9Var);
                if (this.F) {
                    dg9Var.b(this.E);
                }
                r();
                return dg9Var;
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
                        yf9 yf9Var = new yf9(this, messenger);
                        int i = yf9Var.d;
                        yf9Var.d = i + 1;
                        yf9Var.h = i;
                        if (yf9Var.b(1, i, 4, null, null)) {
                            try {
                                yf9Var.a.getBinder().linkToDeath(yf9Var, 0);
                                this.E = yf9Var;
                                return;
                            } catch (RemoteException unused) {
                                yf9Var.binderDied();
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
        if (this.E != null) {
            g(null);
            this.F = false;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((zf9) arrayList.get(i)).c();
            }
            yf9 yf9Var = this.E;
            yf9Var.b(2, 0, 0, null, null);
            yf9Var.b.b.clear();
            yf9Var.a.getBinder().unlinkToDeath(yf9Var, 0);
            yf9Var.r.s.post(new xf9(yf9Var, (byte) 0));
            this.E = null;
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
        if (!this.x || (((uz6) this.h) == null && this.w.isEmpty())) {
            q();
        } else {
            n();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
