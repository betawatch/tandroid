// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class msf extends yb5 {
    @Override // dj0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        iBinder.getClass();
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        return queryLocalInterface instanceof fre ? (fre) queryLocalInterface : new fre(iBinder);
    }

    @Override // dj0
    public final pg4[] f() {
        return o7e.c;
    }

    @Override // dj0
    public final int i() {
        return 17895000;
    }

    @Override // dj0
    public final String l() {
        return "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService";
    }

    @Override // dj0
    public final String n() {
        return "com.google.android.gms.recaptchabase.service.START";
    }

    @Override // dj0
    public final boolean p() {
        return true;
    }

    @Override // dj0
    public final boolean x() {
        return false;
    }
}
