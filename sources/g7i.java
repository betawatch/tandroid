// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class g7i extends p75 {
    @Override // hi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return queryLocalInterface instanceof w9g ? (w9g) queryLocalInterface : new w9g(iBinder, "com.google.android.gms.cast.internal.ICastService", (byte) 3);
    }

    @Override // hi0
    public final sc4[] f() {
        return bhg.e;
    }

    @Override // hi0
    public final int i() {
        return 12451000;
    }

    @Override // hi0
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastService";
    }

    @Override // hi0
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // hi0
    public final boolean x() {
        return true;
    }
}
