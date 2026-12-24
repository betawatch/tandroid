// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cxd extends fj0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxd(rud rudVar, byte b) {
        super(j70.a, rudVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, gj0
    public final /* bridge */ /* synthetic */ void a(vv9 vv9Var) {
        a(vv9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ vv9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // fj0
    public final void n(yb5 yb5Var) {
        switch (this.q) {
            case 0:
                wwd wwdVar = (wwd) yb5Var;
                gxd gxdVar = (gxd) wwdVar.k();
                zwd zwdVar = new zwd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = wwdVar.F;
                Parcel e = gxdVar.e();
                int i = twd.a;
                e.writeStrongBinder(zwdVar);
                twd.c(e, googleSignInOptions);
                gxdVar.f(e, j38.m1);
                break;
            default:
                wwd wwdVar2 = (wwd) yb5Var;
                gxd gxdVar2 = (gxd) wwdVar2.k();
                zwd zwdVar2 = new zwd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = wwdVar2.F;
                Parcel e2 = gxdVar2.e();
                int i2 = twd.a;
                e2.writeStrongBinder(zwdVar2);
                twd.c(e2, googleSignInOptions2);
                gxdVar2.f(e2, j38.n1);
                break;
        }
    }
}
