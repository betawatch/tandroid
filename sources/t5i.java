// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class t5i extends q75 {
    @Override // hi0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        iBinder.getClass();
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        return queryLocalInterface instanceof n4h ? (n4h) queryLocalInterface : new n4h(iBinder);
    }

    @Override // hi0
    public final tc4[] f() {
        return ong.c;
    }

    @Override // hi0
    public final int i() {
        return 17895000;
    }

    @Override // hi0
    public final String l() {
        return "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService";
    }

    @Override // hi0
    public final String n() {
        return "com.google.android.gms.recaptchabase.service.START";
    }

    @Override // hi0
    public final boolean p() {
        return true;
    }

    @Override // hi0
    public final boolean x() {
        return false;
    }
}
