// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bkd extends th0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bkd(rhd rhdVar, byte b) {
        super(y50.a, rhdVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, uh0
    public final /* bridge */ /* synthetic */ void a(gn9 gn9Var) {
        a(gn9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ gn9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // th0
    public final void n(b65 b65Var) {
        switch (this.q) {
            case 0:
                vjd vjdVar = (vjd) b65Var;
                fkd fkdVar = (fkd) vjdVar.k();
                yjd yjdVar = new yjd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = vjdVar.F;
                Parcel e = fkdVar.e();
                int i = sjd.a;
                e.writeStrongBinder(yjdVar);
                sjd.c(e, googleSignInOptions);
                fkdVar.f(e, uv7.m1);
                break;
            default:
                vjd vjdVar2 = (vjd) b65Var;
                fkd fkdVar2 = (fkd) vjdVar2.k();
                yjd yjdVar2 = new yjd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = vjdVar2.F;
                Parcel e2 = fkdVar2.e();
                int i2 = sjd.a;
                e2.writeStrongBinder(yjdVar2);
                sjd.c(e2, googleSignInOptions2);
                fkdVar2.f(e2, uv7.n1);
                break;
        }
    }
}
