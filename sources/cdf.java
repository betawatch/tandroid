// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cdf extends c45 {
    @Override // kh0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        iBinder.getClass();
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        return queryLocalInterface instanceof sbe ? (sbe) queryLocalInterface : new sbe(iBinder);
    }

    @Override // kh0
    public final eb4[] f() {
        return bsd.c;
    }

    @Override // kh0
    public final int i() {
        return 17895000;
    }

    @Override // kh0
    public final String l() {
        return "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService";
    }

    @Override // kh0
    public final String n() {
        return "com.google.android.gms.recaptchabase.service.START";
    }

    @Override // kh0
    public final boolean p() {
        return true;
    }

    @Override // kh0
    public final boolean x() {
        return false;
    }
}
