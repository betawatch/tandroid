// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class irf extends s25 {
    @Override // sg0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        return queryLocalInterface instanceof vme ? (vme) queryLocalInterface : new vme(iBinder);
    }

    @Override // sg0
    public final ga4[] f() {
        return sod.b;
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
