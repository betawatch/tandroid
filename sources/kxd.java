// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
