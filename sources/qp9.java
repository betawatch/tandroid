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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qp9 extends q87 implements ServiceConnection {
    public static final /* synthetic */ int K = 0;
    public kp9 H;
    public boolean I;
    public uj9 J;
    public final ComponentName r;
    public final mp9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public qp9(Context context, ComponentName componentName) {
        super(context, new jc5(componentName, (byte) 10));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new mp9();
    }

    @Override // q87
    public final o87 c(String str) {
        if (str == null) {
            no6.j("initialMemberRouteId cannot be null.");
            return null;
        }
        ww4 ww4Var = (ww4) this.n;
        if (ww4Var != null) {
            List list = ww4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((t77) list.get(i)).d().equals(str)) {
                    op9 op9Var = new op9(this, str);
                    this.w.add(op9Var);
                    if (this.I) {
                        op9Var.b(this.H);
                    }
                    r();
                    return op9Var;
                }
            }
        }
        return null;
    }

    @Override // q87
    public final p87 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        no6.j("routeId cannot be null");
        return null;
    }

    @Override // q87
    public final p87 e(String str, String str2) {
        if (str == null) {
            no6.j("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return o(str, str2);
        }
        no6.j("routeGroupId cannot be null");
        return null;
    }

    @Override // q87
    public final void f(v77 v77Var) {
        if (this.I) {
            kp9 kp9Var = this.H;
            int i = kp9Var.d;
            kp9Var.d = i + 1;
            kp9Var.b(10, i, 0, v77Var != null ? v77Var.a : null, null);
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

    public final pp9 o(String str, String str2) {
        ww4 ww4Var = (ww4) this.n;
        if (ww4Var == null) {
            return null;
        }
        List list = ww4Var.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((t77) list.get(i)).d().equals(str)) {
                pp9 pp9Var = new pp9(this, str, str2);
                this.w.add(pp9Var);
                if (this.I) {
                    pp9Var.b(this.H);
                }
                r();
                return pp9Var;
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
                        kp9 kp9Var = new kp9(this, messenger);
                        int i = kp9Var.d;
                        kp9Var.d = i + 1;
                        kp9Var.h = i;
                        if (kp9Var.b(1, i, 4, null, null)) {
                            try {
                                kp9Var.a.getBinder().linkToDeath(kp9Var, 0);
                                this.H = kp9Var;
                                return;
                            } catch (RemoteException unused) {
                                kp9Var.binderDied();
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
                ((lp9) arrayList.get(i)).c();
            }
            kp9 kp9Var = this.H;
            kp9Var.b(2, 0, 0, null, null);
            kp9Var.b.b.clear();
            kp9Var.a.getBinder().unlinkToDeath(kp9Var, 0);
            kp9Var.r.s.post(new jp9(kp9Var, (byte) 0));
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
        if (!this.x || (((v77) this.h) == null && this.w.isEmpty())) {
            q();
        } else {
            n();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
