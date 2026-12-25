// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class tvd extends fj0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tvd(itd itdVar, byte b) {
        super(j70.a, itdVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, gj0
    public final /* bridge */ /* synthetic */ void a(vu9 vu9Var) {
        a(vu9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ vu9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // fj0
    public final void n(vb5 vb5Var) {
        switch (this.q) {
            case 0:
                nvd nvdVar = (nvd) vb5Var;
                xvd xvdVar = (xvd) nvdVar.k();
                qvd qvdVar = new qvd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = nvdVar.F;
                Parcel e = xvdVar.e();
                int i = kvd.a;
                e.writeStrongBinder(qvdVar);
                kvd.c(e, googleSignInOptions);
                xvdVar.f(e, v28.m1);
                break;
            default:
                nvd nvdVar2 = (nvd) vb5Var;
                xvd xvdVar2 = (xvd) nvdVar2.k();
                qvd qvdVar2 = new qvd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = nvdVar2.F;
                Parcel e2 = xvdVar2.e();
                int i2 = kvd.a;
                e2.writeStrongBinder(qvdVar2);
                kvd.c(e2, googleSignInOptions2);
                xvdVar2.f(e2, v28.n1);
                break;
        }
    }
}
