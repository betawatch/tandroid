// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sbh extends sb5 {
    @Override // aj0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        iBinder.getClass();
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        return queryLocalInterface instanceof lag ? (lag) queryLocalInterface : new lag(iBinder);
    }

    @Override // aj0
    public final ig4[] f() {
        return mtf.c;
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
