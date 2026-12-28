// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class a2i extends p75 {
    @Override // hi0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        iBinder.getClass();
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        return queryLocalInterface instanceof t0h ? (t0h) queryLocalInterface : new t0h(iBinder);
    }

    @Override // hi0
    public final sc4[] f() {
        return fmg.c;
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
