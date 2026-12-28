// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class aji extends p75 {
    @Override // hi0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        return queryLocalInterface instanceof neh ? (neh) queryLocalInterface : new neh(iBinder);
    }

    @Override // hi0
    public final sc4[] f() {
        return qgg.b;
    }

    @Override // hi0
    public final int i() {
        return 12451000;
    }

    @Override // hi0
    public final String l() {
        return "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
    }

    @Override // hi0
    public final String n() {
        return "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START";
    }

    @Override // hi0
    public final boolean x() {
        return true;
    }
}
