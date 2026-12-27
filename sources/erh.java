// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class erh extends rb5 {
    @Override // aj0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        return queryLocalInterface instanceof rmg ? (rmg) queryLocalInterface : new rmg(iBinder);
    }

    @Override // aj0
    public final hg4[] f() {
        return uof.b;
    }

    @Override // aj0
    public final int i() {
        return 12451000;
    }

    @Override // aj0
    public final String l() {
        return "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START";
    }

    @Override // aj0
    public final boolean x() {
        return true;
    }
}
