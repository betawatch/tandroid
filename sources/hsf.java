// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class hsf extends o35 {
    @Override // gh0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        return queryLocalInterface instanceof tne ? (tne) queryLocalInterface : new tne(iBinder);
    }

    @Override // gh0
    public final bb4[] f() {
        return rpd.b;
    }

    @Override // gh0
    public final int i() {
        return 12451000;
    }

    @Override // gh0
    public final String l() {
        return "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
    }

    @Override // gh0
    public final String n() {
        return "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START";
    }

    @Override // gh0
    public final boolean x() {
        return true;
    }
}
