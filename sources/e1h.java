// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class e1h extends w45 {
    public final zoa F;
    public final zoa G;
    public final zoa H;

    public e1h(xf4 xf4Var, c55 c55Var, d55 d55Var, Context context, Looper looper) {
        super(23, xf4Var, c55Var, d55Var, context, looper);
        this.F = new zoa(0);
        this.G = new zoa(0);
        this.H = new zoa(0);
    }

    @Override // bi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof hgi ? (hgi) queryLocalInterface : new hgi(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // bi0
    public final sa4[] f() {
        return wyg.a;
    }

    @Override // bi0
    public final int i() {
        return 11717000;
    }

    @Override // bi0
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // bi0
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // bi0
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

    @Override // bi0
    public final boolean x() {
        return true;
    }
}
