// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class edf extends w15 {
    @Override // ih0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return queryLocalInterface instanceof pfd ? (pfd) queryLocalInterface : new pfd(iBinder, "com.google.android.gms.cast.internal.ICastService", (byte) 3);
    }

    @Override // ih0
    public final da4[] f() {
        return kmd.e;
    }

    @Override // ih0
    public final int i() {
        return 12451000;
    }

    @Override // ih0
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastService";
    }

    @Override // ih0
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // ih0
    public final boolean x() {
        return true;
    }
}
