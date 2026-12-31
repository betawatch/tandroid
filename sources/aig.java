// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class aig extends di0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aig(rfg rfgVar, byte b) {
        super(n60.a, rfgVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, ei0
    public final /* bridge */ /* synthetic */ void a(qi9 qi9Var) {
        a(qi9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ qi9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // di0
    public final void n(w45 w45Var) {
        switch (this.q) {
            case 0:
                uhg uhgVar = (uhg) w45Var;
                eig eigVar = (eig) uhgVar.k();
                xhg xhgVar = new xhg(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = uhgVar.F;
                Parcel e = eigVar.e();
                int i = rhg.a;
                e.writeStrongBinder(xhgVar);
                rhg.c(e, googleSignInOptions);
                eigVar.f(e, ws7.m1);
                break;
            default:
                uhg uhgVar2 = (uhg) w45Var;
                eig eigVar2 = (eig) uhgVar2.k();
                xhg xhgVar2 = new xhg(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = uhgVar2.F;
                Parcel e2 = eigVar2.e();
                int i2 = rhg.a;
                e2.writeStrongBinder(xhgVar2);
                rhg.c(e2, googleSignInOptions2);
                eigVar2.f(e2, ws7.n1);
                break;
        }
    }
}
