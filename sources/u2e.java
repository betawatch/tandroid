// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class u2e extends z55 {
    @Override // rh0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof v8e ? (v8e) queryLocalInterface : new v8e(iBinder);
    }

    @Override // rh0
    public final yb4[] f() {
        return zzd.b;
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
