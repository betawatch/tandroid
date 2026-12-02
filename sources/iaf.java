// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class iaf extends s25 {
    @Override // sg0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        iBinder.getClass();
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        return queryLocalInterface instanceof z8e ? (z8e) queryLocalInterface : new z8e(iBinder);
    }

    @Override // sg0
    public final ga4[] f() {
        return hpd.c;
    }

    @Override // sg0
    public final int i() {
        return 17895000;
    }

    @Override // sg0
    public final String l() {
        return "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService";
    }

    @Override // sg0
    public final String n() {
        return "com.google.android.gms.recaptchabase.service.START";
    }

    @Override // sg0
    public final boolean p() {
        return true;
    }

    @Override // sg0
    public final boolean x() {
        return false;
    }
}
