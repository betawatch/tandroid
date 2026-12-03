// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class azd extends o35 {
    public final lra F;
    public final lra G;
    public final lra H;

    public azd(ag4 ag4Var, v35 v35Var, w35 w35Var, Context context, Looper looper) {
        super(23, ag4Var, v35Var, w35Var, context, looper);
        this.F = new lra(0);
        this.G = new lra(0);
        this.H = new lra(0);
    }

    @Override // gh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof hef ? (hef) queryLocalInterface : new hef(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // gh0
    public final bb4[] f() {
        return dwd.a;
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
