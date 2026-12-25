// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jwf extends vb5 {
    @Override // dj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return queryLocalInterface instanceof zyd ? (zyd) queryLocalInterface : new zyd(iBinder, "com.google.android.gms.cast.internal.ICastService", (byte) 3);
    }

    @Override // dj0
    public final ng4[] f() {
        return y5e.e;
    }

    @Override // dj0
    public final int i() {
        return 12451000;
    }

    @Override // dj0
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastService";
    }

    @Override // dj0
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // dj0
    public final boolean x() {
        return true;
    }
}
