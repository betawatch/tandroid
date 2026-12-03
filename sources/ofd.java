// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ofd extends ih0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ofd(fdd fddVar, byte b) {
        super(n50.a, fddVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, jh0
    public final /* bridge */ /* synthetic */ void a(tj9 tj9Var) {
        a(tj9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ tj9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // ih0
    public final void n(o35 o35Var) {
        switch (this.q) {
            case 0:
                ifd ifdVar = (ifd) o35Var;
                sfd sfdVar = (sfd) ifdVar.k();
                lfd lfdVar = new lfd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = ifdVar.F;
                Parcel e = sfdVar.e();
                int i = ffd.a;
                e.writeStrongBinder(lfdVar);
                ffd.c(e, googleSignInOptions);
                sfdVar.f(e, es7.m1);
                break;
            default:
                ifd ifdVar2 = (ifd) o35Var;
                sfd sfdVar2 = (sfd) ifdVar2.k();
                lfd lfdVar2 = new lfd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = ifdVar2.F;
                Parcel e2 = sfdVar2.e();
                int i2 = ffd.a;
                e2.writeStrongBinder(lfdVar2);
                ffd.c(e2, googleSignInOptions2);
                sfdVar2.f(e2, es7.n1);
                break;
        }
    }
}
