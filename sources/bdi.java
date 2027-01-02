// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bdi extends a35 {
    @Override // ai0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        iBinder.getClass();
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        return queryLocalInterface instanceof ubh ? (ubh) queryLocalInterface : new ubh(iBinder);
    }

    @Override // ai0
    public final a94[] f() {
        return gxg.c;
    }

    @Override // ai0
    public final int i() {
        return 17895000;
    }

    @Override // ai0
    public final String l() {
        return "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService";
    }

    @Override // ai0
    public final String n() {
        return "com.google.android.gms.recaptchabase.service.START";
    }

    @Override // ai0
    public final boolean p() {
        return true;
    }

    @Override // ai0
    public final boolean x() {
        return false;
    }
}
