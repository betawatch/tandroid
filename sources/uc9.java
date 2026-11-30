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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class uc9 extends hy6 implements ServiceConnection {
    public static final /* synthetic */ int H = 0;
    public oc9 E;
    public boolean F;
    public o28 G;
    public final ComponentName r;
    public final qc9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public uc9(Context context, ComponentName componentName) {
        super(context, new yj3((Object) componentName, (byte) 20));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new qc9();
    }

    @Override // hy6
    public final fy6 c(String str) {
        if (str == null) {
            wd6.i("initialMemberRouteId cannot be null.");
            return null;
        }
        ip4 ip4Var = (ip4) this.n;
        if (ip4Var != null) {
            List list = ip4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((kx6) list.get(i)).d().equals(str)) {
                    sc9 sc9Var = new sc9(this, str);
                    this.w.add(sc9Var);
                    if (this.F) {
                        sc9Var.b(this.E);
                    }
                    r();
                    return sc9Var;
                }
            }
        }
        return null;
    }

    @Override // hy6
    public final gy6 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        wd6.i("routeId cannot be null");
        return null;
    }

    @Override // hy6
    public final gy6 e(String str, String str2) {
        if (str == null) {
            wd6.i("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return o(str, str2);
        }
        wd6.i("routeGroupId cannot be null");
        return null;
    }

    @Override // hy6
    public final void f(mx6 mx6Var) {
        if (this.F) {
            oc9 oc9Var = this.E;
            int i = oc9Var.d;
            oc9Var.d = i + 1;
            oc9Var.b(10, i, 0, mx6Var != null ? mx6Var.a : null, null);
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

    public final tc9 o(String str, String str2) {
        ip4 ip4Var = (ip4) this.n;
        if (ip4Var == null) {
            return null;
        }
        List list = ip4Var.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((kx6) list.get(i)).d().equals(str)) {
                tc9 tc9Var = new tc9(this, str, str2);
                this.w.add(tc9Var);
                if (this.F) {
                    tc9Var.b(this.E);
                }
                r();
                return tc9Var;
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
                        oc9 oc9Var = new oc9(this, messenger);
                        int i = oc9Var.d;
                        oc9Var.d = i + 1;
                        oc9Var.h = i;
                        if (oc9Var.b(1, i, 4, null, null)) {
                            try {
                                oc9Var.a.getBinder().linkToDeath(oc9Var, 0);
                                this.E = oc9Var;
                                return;
                            } catch (RemoteException unused) {
                                oc9Var.binderDied();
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
                ((pc9) arrayList.get(i)).c();
            }
            oc9 oc9Var = this.E;
            oc9Var.b(2, 0, 0, null, null);
            oc9Var.b.b.clear();
            oc9Var.a.getBinder().unlinkToDeath(oc9Var, 0);
            oc9Var.r.s.post(new nc9(oc9Var, (byte) 0));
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
        if (!this.x || (((mx6) this.h) == null && this.w.isEmpty())) {
            q();
        } else {
            n();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
