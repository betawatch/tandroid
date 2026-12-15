// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class i2e extends w55 {
    @Override // rh0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof j8e ? (j8e) queryLocalInterface : new j8e(iBinder);
    }

    @Override // rh0
    public final vb4[] f() {
        return nzd.b;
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
