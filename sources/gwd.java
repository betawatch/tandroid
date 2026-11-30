// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gwd extends v15 {
    @Override // hg0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof i2e ? (i2e) queryLocalInterface : new i2e(iBinder);
    }

    @Override // hg0
    public final l94[] f() {
        return ltd.b;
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
