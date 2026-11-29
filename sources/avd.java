// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class avd extends w15 {
    @Override // ih0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof c1e ? (c1e) queryLocalInterface : new c1e(iBinder);
    }

    @Override // ih0
    public final da4[] f() {
        return zrd.b;
    }

    @Override // ih0
    public final int i() {
        return 261200000;
    }

    @Override // ih0
    public final String l() {
        return "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService";
    }

    @Override // ih0
    public final String n() {
        return "com.google.android.gms.cloudmessaging.service.START";
    }

    @Override // ih0
    public final boolean x() {
        return true;
    }
}
