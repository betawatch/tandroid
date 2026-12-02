// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class kxd extends s25 {
    @Override // sg0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof l3e ? (l3e) queryLocalInterface : new l3e(iBinder);
    }

    @Override // sg0
    public final ga4[] f() {
        return qud.b;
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
