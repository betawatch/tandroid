// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ayd extends t25 {
    public final uqa F;
    public final uqa G;
    public final uqa H;

    public ayd(ef4 ef4Var, a35 a35Var, b35 b35Var, Context context, Looper looper) {
        super(23, ef4Var, a35Var, b35Var, context, looper);
        this.F = new uqa(0);
        this.G = new uqa(0);
        this.H = new uqa(0);
    }

    @Override // sg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof hdf ? (hdf) queryLocalInterface : new hdf(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // sg0
    public final ha4[] f() {
        return evd.a;
    }

    @Override // sg0
    public final int i() {
        return 11717000;
    }

    @Override // sg0
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // sg0
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // sg0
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

    @Override // sg0
    public final boolean x() {
        return true;
    }
}
