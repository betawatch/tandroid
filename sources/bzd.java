// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class bzd extends n35 {
    public final lra F;
    public final lra G;
    public final lra H;

    public bzd(zf4 zf4Var, u35 u35Var, v35 v35Var, Context context, Looper looper) {
        super(23, zf4Var, u35Var, v35Var, context, looper);
        this.F = new lra(0);
        this.G = new lra(0);
        this.H = new lra(0);
    }

    @Override // fh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof ief ? (ief) queryLocalInterface : new ief(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // fh0
    public final bb4[] f() {
        return ewd.a;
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
