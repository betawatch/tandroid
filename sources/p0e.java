// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class p0e extends h55 {
    @Override // rh0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof r6e ? (r6e) queryLocalInterface : new r6e(iBinder);
    }

    @Override // rh0
    public final hb4[] f() {
        return vxd.b;
    }

    @Override // rh0
    public final int i() {
        return 261200000;
    }

    @Override // rh0
    public final String l() {
        return "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService";
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.cloudmessaging.service.START";
    }

    @Override // rh0
    public final boolean x() {
        return true;
    }
}
