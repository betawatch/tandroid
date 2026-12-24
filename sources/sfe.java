// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sfe extends yb5 {
    @Override // dj0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof tle ? (tle) queryLocalInterface : new tle(iBinder);
    }

    @Override // dj0
    public final pg4[] f() {
        return cde.b;
    }

    @Override // dj0
    public final int i() {
        return 261200000;
    }

    @Override // dj0
    public final String l() {
        return "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService";
    }

    @Override // dj0
    public final String n() {
        return "com.google.android.gms.cloudmessaging.service.START";
    }

    @Override // dj0
    public final boolean x() {
        return true;
    }
}
