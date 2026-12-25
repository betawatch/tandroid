// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class d8g extends vb5 {
    @Override // dj0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        return queryLocalInterface instanceof r3f ? (r3f) queryLocalInterface : new r3f(iBinder);
    }

    @Override // dj0
    public final ng4[] f() {
        return s5e.b;
    }

    @Override // dj0
    public final int i() {
        return 12451000;
    }

    @Override // dj0
    public final String l() {
        return "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
    }

    @Override // dj0
    public final String n() {
        return "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START";
    }

    @Override // dj0
    public final boolean x() {
        return true;
    }
}
