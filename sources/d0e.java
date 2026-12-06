// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class d0e extends c45 {
    @Override // kh0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof f6e ? (f6e) queryLocalInterface : new f6e(iBinder);
    }

    @Override // kh0
    public final eb4[] f() {
        return jxd.b;
    }

    @Override // kh0
    public final int i() {
        return 261200000;
    }

    @Override // kh0
    public final String l() {
        return "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService";
    }

    @Override // kh0
    public final String n() {
        return "com.google.android.gms.cloudmessaging.service.START";
    }

    @Override // kh0
    public final boolean x() {
        return true;
    }
}
