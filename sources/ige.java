// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ige extends yb5 {
    public final f5b F;
    public final f5b G;
    public final f5b H;

    public ige(am4 am4Var, ec5 ec5Var, fc5 fc5Var, Context context, Looper looper) {
        super(23, am4Var, ec5Var, fc5Var, context, looper);
        this.F = new f5b(0);
        this.G = new f5b(0);
        this.H = new f5b(0);
    }

    @Override // dj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof mvf ? (mvf) queryLocalInterface : new mvf(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // dj0
    public final pg4[] f() {
        return rde.a;
    }

    @Override // dj0
    public final int i() {
        return 11717000;
    }

    @Override // dj0
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // dj0
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // dj0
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

    @Override // dj0
    public final boolean x() {
        return true;
    }
}
