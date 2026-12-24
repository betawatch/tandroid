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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ck9 extends l37 implements ServiceConnection {
    public static final /* synthetic */ int H = 0;
    public wj9 E;
    public boolean F;
    public gh9 G;
    public final ComponentName r;
    public final yj9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public ck9(Context context, ComponentName componentName) {
        super(context, new gm3((Object) componentName, (byte) 21));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new yj9();
    }

    @Override // l37
    public final j37 c(String str) {
        if (str == null) {
            vi6.i("initialMemberRouteId cannot be null.");
            return null;
        }
        ds4 ds4Var = (ds4) this.n;
        if (ds4Var != null) {
            List list = ds4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((o27) list.get(i)).d().equals(str)) {
                    ak9 ak9Var = new ak9(this, str);
                    this.w.add(ak9Var);
                    if (this.F) {
                        ak9Var.b(this.E);
                    }
                    r();
                    return ak9Var;
                }
            }
        }
        return null;
    }

    @Override // l37
    public final k37 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        vi6.i("routeId cannot be null");
        return null;
    }

    @Override // l37
    public final k37 e(String str, String str2) {
        if (str == null) {
            vi6.i("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return o(str, str2);
        }
        vi6.i("routeGroupId cannot be null");
        return null;
    }

    @Override // l37
    public final void f(q27 q27Var) {
        if (this.F) {
            wj9 wj9Var = this.E;
            int i = wj9Var.d;
            wj9Var.d = i + 1;
            wj9Var.b(10, i, 0, q27Var != null ? q27Var.a : null, null);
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

    public final bk9 o(String str, String str2) {
        ds4 ds4Var = (ds4) this.n;
        if (ds4Var == null) {
            return null;
        }
        List list = ds4Var.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((o27) list.get(i)).d().equals(str)) {
                bk9 bk9Var = new bk9(this, str, str2);
                this.w.add(bk9Var);
                if (this.F) {
                    bk9Var.b(this.E);
                }
                r();
                return bk9Var;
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
                        wj9 wj9Var = new wj9(this, messenger);
                        int i = wj9Var.d;
                        wj9Var.d = i + 1;
                        wj9Var.h = i;
                        if (wj9Var.b(1, i, 4, null, null)) {
                            try {
                                wj9Var.a.getBinder().linkToDeath(wj9Var, 0);
                                this.E = wj9Var;
                                return;
                            } catch (RemoteException unused) {
                                wj9Var.binderDied();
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
                ((xj9) arrayList.get(i)).c();
            }
            wj9 wj9Var = this.E;
            wj9Var.b(2, 0, 0, null, null);
            wj9Var.b.b.clear();
            wj9Var.a.getBinder().unlinkToDeath(wj9Var, 0);
            wj9Var.r.s.post(new vj9(wj9Var, (byte) 0));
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
        if (!this.x || (((q27) this.h) == null && this.w.isEmpty())) {
            q();
        } else {
            n();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
