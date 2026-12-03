// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class azd extends m35 {
    public final kra F;
    public final kra G;
    public final kra H;

    public azd(yf4 yf4Var, t35 t35Var, u35 u35Var, Context context, Looper looper) {
        super(23, yf4Var, t35Var, u35Var, context, looper);
        this.F = new kra(0);
        this.G = new kra(0);
        this.H = new kra(0);
    }

    @Override // fh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof hef ? (hef) queryLocalInterface : new hef(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // fh0
    public final ab4[] f() {
        return dwd.a;
    }

    @Override // fh0
    public final int i() {
        return 11717000;
    }

    @Override // fh0
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // fh0
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // fh0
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

    @Override // fh0
    public final boolean x() {
        return true;
    }
}
