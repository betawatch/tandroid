// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class bjf extends k65 {
    @Override // rh0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        iBinder.getClass();
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        return queryLocalInterface instanceof the ? (the) queryLocalInterface : new the(iBinder);
    }

    @Override // rh0
    public final vb4[] f() {
        return vxd.c;
    }

    @Override // rh0
    public final int i() {
        return 17895000;
    }

    @Override // rh0
    public final String l() {
        return "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService";
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.recaptchabase.service.START";
    }

    @Override // rh0
    public final boolean p() {
        return true;
    }

    @Override // rh0
    public final boolean x() {
        return false;
    }
}
