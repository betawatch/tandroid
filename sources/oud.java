// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class oud extends a15 {
    @Override // hg0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof p0e ? (p0e) queryLocalInterface : new p0e(iBinder);
    }

    @Override // hg0
    public final j94[] f() {
        return cpd.b;
    }

    @Override // hg0
    public final int i() {
        return 261200000;
    }

    @Override // hg0
    public final String l() {
        return "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService";
    }

    @Override // hg0
    public final String n() {
        return "com.google.android.gms.cloudmessaging.service.START";
    }

    @Override // hg0
    public final boolean x() {
        return true;
    }
}
