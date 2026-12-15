// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ojd extends th0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ojd(ehd ehdVar, byte b) {
        super(y50.a, ehdVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, uh0
    public final /* bridge */ /* synthetic */ void a(an9 an9Var) {
        a(an9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ an9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // th0
    public final void n(w55 w55Var) {
        switch (this.q) {
            case 0:
                ijd ijdVar = (ijd) w55Var;
                sjd sjdVar = (sjd) ijdVar.k();
                ljd ljdVar = new ljd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = ijdVar.F;
                Parcel e = sjdVar.e();
                int i = fjd.a;
                e.writeStrongBinder(ljdVar);
                fjd.c(e, googleSignInOptions);
                sjdVar.f(e, ov7.m1);
                break;
            default:
                ijd ijdVar2 = (ijd) w55Var;
                sjd sjdVar2 = (sjd) ijdVar2.k();
                ljd ljdVar2 = new ljd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = ijdVar2.F;
                Parcel e2 = sjdVar2.e();
                int i2 = fjd.a;
                e2.writeStrongBinder(ljdVar2);
                fjd.c(e2, googleSignInOptions2);
                sjdVar2.f(e2, ov7.n1);
                break;
        }
    }
}
