// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class a7g extends oa5 {
    @Override // di0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        return queryLocalInterface instanceof n2f ? (n2f) queryLocalInterface : new n2f(iBinder);
    }

    @Override // di0
    public final lf4[] f() {
        return k4e.b;
    }

    @Override // di0
    public final int i() {
        return 12451000;
    }

    @Override // di0
    public final String l() {
        return "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
    }

    @Override // di0
    public final String n() {
        return "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START";
    }

    @Override // di0
    public final boolean x() {
        return true;
    }
}
