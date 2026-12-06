// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hif extends c45 {
    @Override // kh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return queryLocalInterface instanceof skd ? (skd) queryLocalInterface : new skd(iBinder, "com.google.android.gms.cast.internal.ICastService", (byte) 3);
    }

    @Override // kh0
    public final eb4[] f() {
        return qrd.e;
    }

    @Override // kh0
    public final int i() {
        return 12451000;
    }

    @Override // kh0
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastService";
    }

    @Override // kh0
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // kh0
    public final boolean x() {
        return true;
    }
}
