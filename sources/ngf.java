// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ngf extends n35 {
    @Override // fh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return queryLocalInterface instanceof yid ? (yid) queryLocalInterface : new yid(iBinder, "com.google.android.gms.cast.internal.ICastService", (byte) 3);
    }

    @Override // fh0
    public final bb4[] f() {
        return wpd.e;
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
