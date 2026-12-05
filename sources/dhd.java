// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dhd extends ih0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dhd(ued uedVar, byte b) {
        super(n50.a, uedVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, jh0
    public final /* bridge */ /* synthetic */ void a(zk9 zk9Var) {
        a(zk9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ zk9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // ih0
    public final void n(w35 w35Var) {
        switch (this.q) {
            case 0:
                xgd xgdVar = (xgd) w35Var;
                hhd hhdVar = (hhd) xgdVar.k();
                ahd ahdVar = new ahd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = xgdVar.F;
                Parcel e = hhdVar.e();
                int i = ugd.a;
                e.writeStrongBinder(ahdVar);
                ugd.c(e, googleSignInOptions);
                hhdVar.f(e, rt7.m1);
                break;
            default:
                xgd xgdVar2 = (xgd) w35Var;
                hhd hhdVar2 = (hhd) xgdVar2.k();
                ahd ahdVar2 = new ahd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = xgdVar2.F;
                Parcel e2 = hhdVar2.e();
                int i2 = ugd.a;
                e2.writeStrongBinder(ahdVar2);
                ugd.c(e2, googleSignInOptions2);
                hhdVar2.f(e2, rt7.n1);
                break;
        }
    }
}
