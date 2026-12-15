// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class m3e extends b65 {
    public final ova F;
    public final ova G;
    public final ova H;

    public m3e(hh4 hh4Var, i65 i65Var, j65 j65Var, Context context, Looper looper) {
        super(23, hh4Var, i65Var, j65Var, context, looper);
        this.F = new ova(0);
        this.G = new ova(0);
        this.H = new ova(0);
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof tif ? (tif) queryLocalInterface : new tif(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // rh0
    public final yb4[] f() {
        return q0e.a;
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
