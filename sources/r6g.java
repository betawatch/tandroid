// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class r6g extends ji0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6g(h4g h4gVar, byte b) {
        super(s60.a, h4gVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, ki0
    public final /* bridge */ /* synthetic */ void a(km9 km9Var) {
        a(km9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ km9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // ji0
    public final void n(p75 p75Var) {
        switch (this.q) {
            case 0:
                l6g l6gVar = (l6g) p75Var;
                v6g v6gVar = (v6g) l6gVar.k();
                o6g o6gVar = new o6g(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = l6gVar.F;
                Parcel e = v6gVar.e();
                int i = i6g.a;
                e.writeStrongBinder(o6gVar);
                i6g.c(e, googleSignInOptions);
                v6gVar.f(e, yv7.m1);
                break;
            default:
                l6g l6gVar2 = (l6g) p75Var;
                v6g v6gVar2 = (v6g) l6gVar2.k();
                o6g o6gVar2 = new o6g(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = l6gVar2.F;
                Parcel e2 = v6gVar2.e();
                int i2 = i6g.a;
                e2.writeStrongBinder(o6gVar2);
                i6g.c(e2, googleSignInOptions2);
                v6gVar2.f(e2, yv7.n1);
                break;
        }
    }
}
