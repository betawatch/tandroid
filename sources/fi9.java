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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fi9 extends g27 implements ServiceConnection {
    public static final /* synthetic */ int H = 0;
    public zh9 E;
    public boolean F;
    public y78 G;
    public final ComponentName r;
    public final bi9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public fi9(Context context, ComponentName componentName) {
        super(context, new yl4((Object) componentName, (byte) 18));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new bi9();
    }

    @Override // g27
    public final e27 c(String str) {
        if (str == null) {
            hi6.j("initialMemberRouteId cannot be null.");
            return null;
        }
        ds4 ds4Var = (ds4) this.n;
        if (ds4Var != null) {
            List list = ds4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((j17) list.get(i)).d().equals(str)) {
                    di9 di9Var = new di9(this, str);
                    this.w.add(di9Var);
                    if (this.F) {
                        di9Var.b(this.E);
                    }
                    r();
                    return di9Var;
                }
            }
        }
        return null;
    }

    @Override // g27
    public final f27 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        hi6.j("routeId cannot be null");
        return null;
    }

    @Override // g27
    public final f27 e(String str, String str2) {
        if (str == null) {
            hi6.j("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return o(str, str2);
        }
        hi6.j("routeGroupId cannot be null");
        return null;
    }

    @Override // g27
    public final void f(l17 l17Var) {
        if (this.F) {
            zh9 zh9Var = this.E;
            int i = zh9Var.d;
            zh9Var.d = i + 1;
            zh9Var.b(10, i, 0, l17Var != null ? l17Var.a : null, null);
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

    public final ei9 o(String str, String str2) {
        ds4 ds4Var = (ds4) this.n;
        if (ds4Var == null) {
            return null;
        }
        List list = ds4Var.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((j17) list.get(i)).d().equals(str)) {
                ei9 ei9Var = new ei9(this, str, str2);
                this.w.add(ei9Var);
                if (this.F) {
                    ei9Var.b(this.E);
                }
                r();
                return ei9Var;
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
                        zh9 zh9Var = new zh9(this, messenger);
                        int i = zh9Var.d;
                        zh9Var.d = i + 1;
                        zh9Var.h = i;
                        if (zh9Var.b(1, i, 4, null, null)) {
                            try {
                                zh9Var.a.getBinder().linkToDeath(zh9Var, 0);
                                this.E = zh9Var;
                                return;
                            } catch (RemoteException unused) {
                                zh9Var.binderDied();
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
                ((ai9) arrayList.get(i)).c();
            }
            zh9 zh9Var = this.E;
            zh9Var.b(2, 0, 0, null, null);
            zh9Var.b.b.clear();
            zh9Var.a.getBinder().unlinkToDeath(zh9Var, 0);
            zh9Var.r.s.post(new yh9(zh9Var, (byte) 0));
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
        if (!this.x || (((l17) this.h) == null && this.w.isEmpty())) {
            q();
        } else {
            n();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
