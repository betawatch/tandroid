// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hdi extends w45 {
    @Override // bi0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        iBinder.getClass();
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        return queryLocalInterface instanceof bch ? (bch) queryLocalInterface : new bch(iBinder);
    }

    @Override // bi0
    public final sa4[] f() {
        return nxg.c;
    }

    @Override // bi0
    public final int i() {
        return 17895000;
    }

    @Override // bi0
    public final String l() {
        return "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService";
    }

    @Override // bi0
    public final String n() {
        return "com.google.android.gms.recaptchabase.service.START";
    }

    @Override // bi0
    public final boolean p() {
        return true;
    }

    @Override // bi0
    public final boolean x() {
        return false;
    }
}
