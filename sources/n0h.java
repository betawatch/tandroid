// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class n0h extends w45 {
    @Override // bi0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof p6h ? (p6h) queryLocalInterface : new p6h(iBinder);
    }

    @Override // bi0
    public final sa4[] f() {
        return iyg.b;
    }

    @Override // bi0
    public final int i() {
        return 261200000;
    }

    @Override // bi0
    public final String l() {
        return "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService";
    }

    @Override // bi0
    public final String n() {
        return "com.google.android.gms.cloudmessaging.service.START";
    }

    @Override // bi0
    public final boolean x() {
        return true;
    }
}
