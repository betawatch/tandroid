// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jxf extends rb5 {
    @Override // aj0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof k3g ? (k3g) queryLocalInterface : new k3g(iBinder);
    }

    @Override // aj0
    public final hg4[] f() {
        return evf.b;
    }

    @Override // aj0
    public final int i() {
        return 261200000;
    }

    @Override // aj0
    public final String l() {
        return "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService";
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.gms.cloudmessaging.service.START";
    }

    @Override // aj0
    public final boolean x() {
        return true;
    }
}
