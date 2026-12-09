// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class n1e extends h55 {
    public final hua F;
    public final hua G;
    public final hua H;

    public n1e(rg4 rg4Var, n55 n55Var, o55 o55Var, Context context, Looper looper) {
        super(23, rg4Var, n55Var, o55Var, context, looper);
        this.F = new hua(0);
        this.G = new hua(0);
        this.H = new hua(0);
    }

    @Override // qh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof vgf ? (vgf) queryLocalInterface : new vgf(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // qh0
    public final ib4[] f() {
        return ryd.a;
    }

    @Override // qh0
    public final int i() {
        return 11717000;
    }

    @Override // qh0
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // qh0
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // qh0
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

    @Override // qh0
    public final boolean x() {
        return true;
    }
}
