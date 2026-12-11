// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sif extends h55 {
    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return queryLocalInterface instanceof eld ? (eld) queryLocalInterface : new eld(iBinder, "com.google.android.gms.cast.internal.ICastService", (byte) 3);
    }

    @Override // rh0
    public final hb4[] f() {
        return csd.e;
    }

    @Override // rh0
    public final int i() {
        return 12451000;
    }

    @Override // rh0
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastService";
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // rh0
    public final boolean x() {
        return true;
    }
}
