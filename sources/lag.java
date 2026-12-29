// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lag extends ji0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lag(b8g b8gVar, byte b) {
        super(s60.a, b8gVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, ki0
    public final /* bridge */ /* synthetic */ void a(do9 do9Var) {
        a(do9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ do9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // ji0
    public final void n(q75 q75Var) {
        switch (this.q) {
            case 0:
                fag fagVar = (fag) q75Var;
                pag pagVar = (pag) fagVar.k();
                iag iagVar = new iag(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = fagVar.F;
                Parcel e = pagVar.e();
                int i = cag.a;
                e.writeStrongBinder(iagVar);
                cag.c(e, googleSignInOptions);
                pagVar.f(e, ex7.m1);
                break;
            default:
                fag fagVar2 = (fag) q75Var;
                pag pagVar2 = (pag) fagVar2.k();
                iag iagVar2 = new iag(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = fagVar2.F;
                Parcel e2 = pagVar2.e();
                int i2 = cag.a;
                e2.writeStrongBinder(iagVar2);
                cag.c(e2, googleSignInOptions2);
                pagVar2.f(e2, ex7.n1);
                break;
        }
    }
}
