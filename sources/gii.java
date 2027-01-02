// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gii extends a35 {
    @Override // ai0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return queryLocalInterface instanceof zkg ? (zkg) queryLocalInterface : new zkg(iBinder, "com.google.android.gms.cast.internal.ICastService", (byte) 3);
    }

    @Override // ai0
    public final a94[] f() {
        return esg.e;
    }

    @Override // ai0
    public final int i() {
        return 12451000;
    }

    @Override // ai0
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastService";
    }

    @Override // ai0
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // ai0
    public final boolean x() {
        return true;
    }
}
