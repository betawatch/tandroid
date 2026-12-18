// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fvf extends oa5 {
    @Override // di0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return queryLocalInterface instanceof uxd ? (uxd) queryLocalInterface : new uxd(iBinder, "com.google.android.gms.cast.internal.ICastService", (byte) 3);
    }

    @Override // di0
    public final lf4[] f() {
        return r4e.e;
    }

    @Override // di0
    public final int i() {
        return 12451000;
    }

    @Override // di0
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastService";
    }

    @Override // di0
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // di0
    public final boolean x() {
        return true;
    }
}
