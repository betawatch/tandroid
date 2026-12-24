// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class hof extends k65 {
    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return queryLocalInterface instanceof sqd ? (sqd) queryLocalInterface : new sqd(iBinder, "com.google.android.gms.cast.internal.ICastService", (byte) 3);
    }

    @Override // rh0
    public final vb4[] f() {
        return pxd.e;
    }

    @Override // rh0
    public final int i() {
        return 12451000;
    }

    @Override // rh0
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastService";
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // rh0
    public final boolean x() {
        return true;
    }
}
