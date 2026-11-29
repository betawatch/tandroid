// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class rvd extends w15 {
    public final poa F;
    public final poa G;
    public final poa H;

    public rvd(c25 c25Var, d25 d25Var, q0c q0cVar, Context context, Looper looper) {
        super(23, c25Var, d25Var, q0cVar, context, looper);
        this.F = new poa(0);
        this.G = new poa(0);
        this.H = new poa(0);
    }

    @Override // ih0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof zaf ? (zaf) queryLocalInterface : new zaf(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // ih0
    public final da4[] f() {
        return qsd.a;
    }

    @Override // ih0
    public final int i() {
        return 11717000;
    }

    @Override // ih0
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // ih0
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // ih0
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

    @Override // ih0
    public final boolean x() {
        return true;
    }
}
