// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class mgf extends m35 {
    @Override // fh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return queryLocalInterface instanceof xid ? (xid) queryLocalInterface : new xid(iBinder, "com.google.android.gms.cast.internal.ICastService", (byte) 3);
    }

    @Override // fh0
    public final ab4[] f() {
        return vpd.e;
    }

    @Override // fh0
    public final int i() {
        return 12451000;
    }

    @Override // fh0
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastService";
    }

    @Override // fh0
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // fh0
    public final boolean x() {
        return true;
    }
}
