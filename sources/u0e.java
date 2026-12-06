// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class u0e extends c45 {
    public final kta F;
    public final kta G;
    public final kta H;

    public u0e(ng4 ng4Var, j45 j45Var, k45 k45Var, Context context, Looper looper) {
        super(23, ng4Var, j45Var, k45Var, context, looper);
        this.F = new kta(0);
        this.G = new kta(0);
        this.H = new kta(0);
    }

    @Override // kh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof cgf ? (cgf) queryLocalInterface : new cgf(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // kh0
    public final eb4[] f() {
        return yxd.a;
    }

    @Override // kh0
    public final int i() {
        return 11717000;
    }

    @Override // kh0
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // kh0
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // kh0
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

    @Override // kh0
    public final boolean x() {
        return true;
    }
}
