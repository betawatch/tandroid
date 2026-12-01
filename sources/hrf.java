// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hrf extends t25 {
    @Override // sg0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        return queryLocalInterface instanceof ume ? (ume) queryLocalInterface : new ume(iBinder);
    }

    @Override // sg0
    public final ha4[] f() {
        return rod.b;
    }

    @Override // sg0
    public final int i() {
        return 12451000;
    }

    @Override // sg0
    public final String l() {
        return "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
    }

    @Override // sg0
    public final String n() {
        return "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START";
    }

    @Override // sg0
    public final boolean x() {
        return true;
    }
}
