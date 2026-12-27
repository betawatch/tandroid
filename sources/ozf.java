// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ozf extends sb5 {
    public final x4b F;
    public final x4b G;
    public final x4b H;

    public ozf(tl4 tl4Var, yb5 yb5Var, zb5 zb5Var, Context context, Looper looper) {
        super(23, tl4Var, yb5Var, zb5Var, context, looper);
        this.F = new x4b(0);
        this.G = new x4b(0);
        this.H = new x4b(0);
    }

    @Override // aj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof teh ? (teh) queryLocalInterface : new teh(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // aj0
    public final ig4[] f() {
        return exf.a;
    }

    @Override // aj0
    public final int i() {
        return 11717000;
    }

    @Override // aj0
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // aj0
    public final void t(int i) {
        super.t(i);
        synchronized (this.F) {
            this.F.clear();
        }
        synchronized (this.G) {
            this.G.clear();
        }
        synchronized (this.H) {
            this.H.clear();
        }
    }

    @Override // aj0
    public final boolean x() {
        return true;
    }
}
