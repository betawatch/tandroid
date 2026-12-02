// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class nff extends s25 {
    @Override // sg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return queryLocalInterface instanceof zhd ? (zhd) queryLocalInterface : new zhd(iBinder, "com.google.android.gms.cast.internal.ICastService", (byte) 3);
    }

    @Override // sg0
    public final ga4[] f() {
        return wod.e;
    }

    @Override // sg0
    public final int i() {
        return 12451000;
    }

    @Override // sg0
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastService";
    }

    @Override // sg0
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // sg0
    public final boolean x() {
        return true;
    }
}
