// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jyd extends m35 {
    @Override // fh0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof k4e ? (k4e) queryLocalInterface : new k4e(iBinder);
    }

    @Override // fh0
    public final ab4[] f() {
        return ovd.b;
    }

    @Override // fh0
    public final int i() {
        return 261200000;
    }

    @Override // fh0
    public final String l() {
        return "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService";
    }

    @Override // fh0
    public final String n() {
        return "com.google.android.gms.cloudmessaging.service.START";
    }

    @Override // fh0
    public final boolean x() {
        return true;
    }
}
