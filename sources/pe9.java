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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class pe9 extends yz6 implements ServiceConnection {
    public static final /* synthetic */ int H = 0;
    public je9 E;
    public boolean F;
    public i48 G;
    public final ComponentName r;
    public final le9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public pe9(Context context, ComponentName componentName) {
        super(context, new gj4((Object) componentName, (byte) 17));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new le9();
    }

    @Override // yz6
    public final wz6 c(String str) {
        if (str == null) {
            pf6.i("initialMemberRouteId cannot be null.");
            return null;
        }
        zq4 zq4Var = (zq4) this.n;
        if (zq4Var != null) {
            List list = zq4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((bz6) list.get(i)).d().equals(str)) {
                    ne9 ne9Var = new ne9(this, str);
                    this.w.add(ne9Var);
                    if (this.F) {
                        ne9Var.b(this.E);
                    }
                    r();
                    return ne9Var;
                }
            }
        }
        return null;
    }

    @Override // yz6
    public final xz6 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        pf6.i("routeId cannot be null");
        return null;
    }

    @Override // yz6
    public final xz6 e(String str, String str2) {
        if (str == null) {
            pf6.i("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return o(str, str2);
        }
        pf6.i("routeGroupId cannot be null");
        return null;
    }

    @Override // yz6
    public final void f(dz6 dz6Var) {
        if (this.F) {
            je9 je9Var = this.E;
            int i = je9Var.d;
            je9Var.d = i + 1;
            je9Var.b(10, i, 0, dz6Var != null ? dz6Var.a : null, null);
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

    public final oe9 o(String str, String str2) {
        zq4 zq4Var = (zq4) this.n;
        if (zq4Var == null) {
            return null;
        }
        List list = zq4Var.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((bz6) list.get(i)).d().equals(str)) {
                oe9 oe9Var = new oe9(this, str, str2);
                this.w.add(oe9Var);
                if (this.F) {
                    oe9Var.b(this.E);
                }
                r();
                return oe9Var;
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
                        je9 je9Var = new je9(this, messenger);
                        int i = je9Var.d;
                        je9Var.d = i + 1;
                        je9Var.h = i;
                        if (je9Var.b(1, i, 4, null, null)) {
                            try {
                                je9Var.a.getBinder().linkToDeath(je9Var, 0);
                                this.E = je9Var;
                                return;
                            } catch (RemoteException unused) {
                                je9Var.binderDied();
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
                ((ke9) arrayList.get(i)).c();
            }
            je9 je9Var = this.E;
            je9Var.b(2, 0, 0, null, null);
            je9Var.b.b.clear();
            je9Var.a.getBinder().unlinkToDeath(je9Var, 0);
            je9Var.r.s.post(new ie9(je9Var, (byte) 0));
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
        if (!this.x || (((dz6) this.h) == null && this.w.isEmpty())) {
            q();
        } else {
            n();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
