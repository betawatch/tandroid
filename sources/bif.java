// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class bif extends w35 {
    @Override // gh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return queryLocalInterface instanceof nkd ? (nkd) queryLocalInterface : new nkd(iBinder, "com.google.android.gms.cast.internal.ICastService", (byte) 3);
    }

    @Override // gh0
    public final ab4[] f() {
        return lrd.e;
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
