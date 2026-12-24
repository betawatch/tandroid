// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class f6e extends k65 {
    @Override // rh0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof fce ? (fce) queryLocalInterface : new fce(iBinder);
    }

    @Override // rh0
    public final vb4[] f() {
        return f3e.b;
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
