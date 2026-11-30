// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mdd extends jg0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mdd(dbd dbdVar, byte b) {
        super(p40.a, dbdVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, kg0
    public final /* bridge */ /* synthetic */ void a(zh9 zh9Var) {
        a(zh9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ zh9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // jg0
    public final void n(v15 v15Var) {
        switch (this.q) {
            case 0:
                gdd gddVar = (gdd) v15Var;
                qdd qddVar = (qdd) gddVar.k();
                jdd jddVar = new jdd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = gddVar.F;
                Parcel e = qddVar.e();
                int i = ddd.a;
                e.writeStrongBinder(jddVar);
                ddd.c(e, googleSignInOptions);
                qddVar.f(e, lq7.m1);
                break;
            default:
                gdd gddVar2 = (gdd) v15Var;
                qdd qddVar2 = (qdd) gddVar2.k();
                jdd jddVar2 = new jdd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = gddVar2.F;
                Parcel e2 = qddVar2.e();
                int i2 = ddd.a;
                e2.writeStrongBinder(jddVar2);
                ddd.c(e2, googleSignInOptions2);
                qddVar2.f(e2, lq7.n1);
                break;
        }
    }
}
