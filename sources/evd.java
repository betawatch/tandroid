// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class evd extends a15 {
    public final goa F;
    public final goa G;
    public final goa H;

    public evd(h15 h15Var, i15 i15Var, f0c f0cVar, Context context, Looper looper) {
        super(23, h15Var, i15Var, f0cVar, context, looper);
        this.F = new goa(0);
        this.G = new goa(0);
        this.H = new goa(0);
    }

    @Override // hg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof naf ? (naf) queryLocalInterface : new naf(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // hg0
    public final j94[] f() {
        return zrd.a;
    }

    @Override // hg0
    public final int i() {
        return 11717000;
    }

    @Override // hg0
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // hg0
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // hg0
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

    @Override // hg0
    public final boolean x() {
        return true;
    }
}
