// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dah extends rb5 {
    @Override // aj0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        iBinder.getClass();
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        return queryLocalInterface instanceof x8g ? (x8g) queryLocalInterface : new x8g(iBinder);
    }

    @Override // aj0
    public final hg4[] f() {
        return juf.c;
    }

    @Override // aj0
    public final int i() {
        return 17895000;
    }

    @Override // aj0
    public final String l() {
        return "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService";
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.gms.recaptchabase.service.START";
    }

    @Override // aj0
    public final boolean p() {
        return true;
    }

    @Override // aj0
    public final boolean x() {
        return false;
    }
}
