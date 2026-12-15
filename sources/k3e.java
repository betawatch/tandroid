// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class k3e extends z55 {
    public final mva F;
    public final mva G;
    public final mva H;

    public k3e(hh4 hh4Var, g65 g65Var, h65 h65Var, Context context, Looper looper) {
        super(23, hh4Var, g65Var, h65Var, context, looper);
        this.F = new mva(0);
        this.G = new mva(0);
        this.H = new mva(0);
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof rif ? (rif) queryLocalInterface : new rif(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // rh0
    public final yb4[] f() {
        return o0e.a;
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
