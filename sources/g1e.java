// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class g1e extends h55 {
    public final aua F;
    public final aua G;
    public final aua H;

    public g1e(qg4 qg4Var, n55 n55Var, o55 o55Var, Context context, Looper looper) {
        super(23, qg4Var, n55Var, o55Var, context, looper);
        this.F = new aua(0);
        this.G = new aua(0);
        this.H = new aua(0);
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof ngf ? (ngf) queryLocalInterface : new ngf(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // rh0
    public final hb4[] f() {
        return kyd.a;
    }

    @Override // rh0
    public final int i() {
        return 11717000;
    }

    @Override // rh0
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // rh0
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

    @Override // rh0
    public final boolean x() {
        return true;
    }
}
