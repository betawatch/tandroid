// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ibf extends n35 {
    @Override // fh0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        iBinder.getClass();
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        return queryLocalInterface instanceof y9e ? (y9e) queryLocalInterface : new y9e(iBinder);
    }

    @Override // fh0
    public final bb4[] f() {
        return hqd.c;
    }

    @Override // fh0
    public final int i() {
        return 17895000;
    }

    @Override // fh0
    public final String l() {
        return "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService";
    }

    @Override // fh0
    public final String n() {
        return "com.google.android.gms.recaptchabase.service.START";
    }

    @Override // fh0
    public final boolean p() {
        return true;
    }

    @Override // fh0
    public final boolean x() {
        return false;
    }
}
