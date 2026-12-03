// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ofd extends hh0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ofd(fdd fddVar, byte b) {
        super(m50.a, fddVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, ih0
    public final /* bridge */ /* synthetic */ void a(sj9 sj9Var) {
        a(sj9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ sj9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // hh0
    public final void n(m35 m35Var) {
        switch (this.q) {
            case 0:
                ifd ifdVar = (ifd) m35Var;
                sfd sfdVar = (sfd) ifdVar.k();
                lfd lfdVar = new lfd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = ifdVar.F;
                Parcel e = sfdVar.e();
                int i = ffd.a;
                e.writeStrongBinder(lfdVar);
                ffd.c(e, googleSignInOptions);
                sfdVar.f(e, ds7.m1);
                break;
            default:
                ifd ifdVar2 = (ifd) m35Var;
                sfd sfdVar2 = (sfd) ifdVar2.k();
                lfd lfdVar2 = new lfd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = ifdVar2.F;
                Parcel e2 = sfdVar2.e();
                int i2 = ffd.a;
                e2.writeStrongBinder(lfdVar2);
                ffd.c(e2, googleSignInOptions2);
                sfdVar2.f(e2, ds7.n1);
                break;
        }
    }
}
