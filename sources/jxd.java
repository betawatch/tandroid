// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jxd extends t25 {
    @Override // sg0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof k3e ? (k3e) queryLocalInterface : new k3e(iBinder);
    }

    @Override // sg0
    public final ha4[] f() {
        return pud.b;
    }

    @Override // sg0
    public final int i() {
        return 261200000;
    }

    @Override // sg0
    public final String l() {
        return "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService";
    }

    @Override // sg0
    public final String n() {
        return "com.google.android.gms.cloudmessaging.service.START";
    }

    @Override // sg0
    public final boolean x() {
        return true;
    }
}
