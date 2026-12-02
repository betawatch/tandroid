// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class kyd extends n35 {
    @Override // fh0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof l4e ? (l4e) queryLocalInterface : new l4e(iBinder);
    }

    @Override // fh0
    public final bb4[] f() {
        return pvd.b;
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
