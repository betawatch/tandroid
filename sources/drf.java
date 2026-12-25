// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class drf extends vb5 {
    @Override // dj0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        iBinder.getClass();
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        return queryLocalInterface instanceof wpe ? (wpe) queryLocalInterface : new wpe(iBinder);
    }

    @Override // dj0
    public final ng4[] f() {
        return w8e.c;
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
