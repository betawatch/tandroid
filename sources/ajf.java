// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ajf extends h55 {
    @Override // qh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return queryLocalInterface instanceof lld ? (lld) queryLocalInterface : new lld(iBinder, "com.google.android.gms.cast.internal.ICastService", (byte) 3);
    }

    @Override // qh0
    public final ib4[] f() {
        return isd.e;
    }

    @Override // qh0
    public final int i() {
        return 12451000;
    }

    @Override // qh0
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastService";
    }

    @Override // qh0
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // qh0
    public final boolean x() {
        return true;
    }
}
