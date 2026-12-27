// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uef extends cj0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uef(icf icfVar, byte b) {
        super(h70.a, icfVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, dj0
    public final /* bridge */ /* synthetic */ void a(ru9 ru9Var) {
        a(ru9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ ru9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // cj0
    public final void n(rb5 rb5Var) {
        switch (this.q) {
            case 0:
                oef oefVar = (oef) rb5Var;
                yef yefVar = (yef) oefVar.k();
                ref refVar = new ref(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = oefVar.F;
                Parcel e = yefVar.e();
                int i = lef.a;
                e.writeStrongBinder(refVar);
                lef.c(e, googleSignInOptions);
                yefVar.f(e, q28.m1);
                break;
            default:
                oef oefVar2 = (oef) rb5Var;
                yef yefVar2 = (yef) oefVar2.k();
                ref refVar2 = new ref(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = oefVar2.F;
                Parcel e2 = yefVar2.e();
                int i2 = lef.a;
                e2.writeStrongBinder(refVar2);
                lef.c(e2, googleSignInOptions2);
                yefVar2.f(e2, q28.n1);
                break;
        }
    }
}
