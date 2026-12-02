// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
