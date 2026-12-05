// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class q0e extends w35 {
    public final xsa F;
    public final xsa G;
    public final xsa H;

    public q0e(jg4 jg4Var, d45 d45Var, e45 e45Var, Context context, Looper looper) {
        super(23, jg4Var, d45Var, e45Var, context, looper);
        this.F = new xsa(0);
        this.G = new xsa(0);
        this.H = new xsa(0);
    }

    @Override // gh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof wff ? (wff) queryLocalInterface : new wff(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // gh0
    public final ab4[] f() {
        return txd.a;
    }

    @Override // gh0
    public final int i() {
        return 11717000;
    }

    @Override // gh0
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // gh0
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // gh0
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

    @Override // gh0
    public final boolean x() {
        return true;
    }
}
