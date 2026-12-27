// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jgf extends cj0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jgf(xdf xdfVar, byte b) {
        super(h70.a, xdfVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, dj0
    public final /* bridge */ /* synthetic */ void a(qv9 qv9Var) {
        a(qv9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ qv9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // cj0
    public final void n(sb5 sb5Var) {
        switch (this.q) {
            case 0:
                dgf dgfVar = (dgf) sb5Var;
                ngf ngfVar = (ngf) dgfVar.k();
                ggf ggfVar = new ggf(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = dgfVar.F;
                Parcel e = ngfVar.e();
                int i = agf.a;
                e.writeStrongBinder(ggfVar);
                agf.c(e, googleSignInOptions);
                ngfVar.f(e, e38.m1);
                break;
            default:
                dgf dgfVar2 = (dgf) sb5Var;
                ngf ngfVar2 = (ngf) dgfVar2.k();
                ggf ggfVar2 = new ggf(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = dgfVar2.F;
                Parcel e2 = ngfVar2.e();
                int i2 = agf.a;
                e2.writeStrongBinder(ggfVar2);
                agf.c(e2, googleSignInOptions2);
                ngfVar2.f(e2, e38.n1);
                break;
        }
    }
}
