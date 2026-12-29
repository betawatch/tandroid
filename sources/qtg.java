// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qtg extends q75 {
    public final qva F;
    public final qva G;
    public final qva H;

    public qtg(bi4 bi4Var, x75 x75Var, y75 y75Var, Context context, Looper looper) {
        super(23, bi4Var, x75Var, y75Var, context, looper);
        this.F = new qva(0);
        this.G = new qva(0);
        this.H = new qva(0);
    }

    @Override // hi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof u8i ? (u8i) queryLocalInterface : new u8i(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // hi0
    public final tc4[] f() {
        return frg.a;
    }

    @Override // hi0
    public final int i() {
        return 11717000;
    }

    @Override // hi0
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // hi0
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // hi0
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

    @Override // hi0
    public final boolean x() {
        return true;
    }
}
