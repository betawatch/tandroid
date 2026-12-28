// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class fpg extends p75 {
    @Override // hi0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof gvg ? (gvg) queryLocalInterface : new gvg(iBinder);
    }

    @Override // hi0
    public final sc4[] f() {
        return ang.b;
    }

    @Override // hi0
    public final int i() {
        return 261200000;
    }

    @Override // hi0
    public final String l() {
        return "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService";
    }

    @Override // hi0
    public final String n() {
        return "com.google.android.gms.cloudmessaging.service.START";
    }

    @Override // hi0
    public final boolean x() {
        return true;
    }
}
