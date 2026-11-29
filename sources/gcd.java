// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gcd extends kh0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gcd(x9d x9dVar, byte b) {
        super(p50.a, x9dVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, lh0
    public final /* bridge */ /* synthetic */ void a(ch9 ch9Var) {
        a(ch9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ ch9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // kh0
    public final void n(w15 w15Var) {
        switch (this.q) {
            case 0:
                acd acdVar = (acd) w15Var;
                kcd kcdVar = (kcd) acdVar.k();
                dcd dcdVar = new dcd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = acdVar.F;
                Parcel e = kcdVar.e();
                int i = xbd.a;
                e.writeStrongBinder(dcdVar);
                xbd.c(e, googleSignInOptions);
                kcdVar.f(e, op7.m1);
                break;
            default:
                acd acdVar2 = (acd) w15Var;
                kcd kcdVar2 = (kcd) acdVar2.k();
                dcd dcdVar2 = new dcd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = acdVar2.F;
                Parcel e2 = kcdVar2.e();
                int i2 = xbd.a;
                e2.writeStrongBinder(dcdVar2);
                xbd.c(e2, googleSignInOptions2);
                kcdVar2.f(e2, op7.n1);
                break;
        }
    }
}
