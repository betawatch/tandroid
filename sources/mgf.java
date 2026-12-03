// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class mgf extends o35 {
    @Override // gh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return queryLocalInterface instanceof xid ? (xid) queryLocalInterface : new xid(iBinder, "com.google.android.gms.cast.internal.ICastService", (byte) 3);
    }

    @Override // gh0
    public final bb4[] f() {
        return vpd.e;
    }

    @Override // gh0
    public final int i() {
        return 12451000;
    }

    @Override // gh0
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastService";
    }

    @Override // gh0
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // gh0
    public final boolean x() {
        return true;
    }
}
