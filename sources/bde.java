// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bde extends oa5 {
    @Override // di0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof dje ? (dje) queryLocalInterface : new dje(iBinder);
    }

    @Override // di0
    public final lf4[] f() {
        return nae.b;
    }

    @Override // di0
    public final int i() {
        return 261200000;
    }

    @Override // di0
    public final String l() {
        return "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService";
    }

    @Override // di0
    public final String n() {
        return "com.google.android.gms.cloudmessaging.service.START";
    }

    @Override // di0
    public final boolean x() {
        return true;
    }
}
