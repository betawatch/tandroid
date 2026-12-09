// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class cid extends sh0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cid(tfd tfdVar, byte b) {
        super(x50.a, tfdVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, th0
    public final /* bridge */ /* synthetic */ void a(em9 em9Var) {
        a(em9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ em9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // sh0
    public final void n(h55 h55Var) {
        switch (this.q) {
            case 0:
                whd whdVar = (whd) h55Var;
                gid gidVar = (gid) whdVar.k();
                zhd zhdVar = new zhd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = whdVar.F;
                Parcel e = gidVar.e();
                int i = thd.a;
                e.writeStrongBinder(zhdVar);
                thd.c(e, googleSignInOptions);
                gidVar.f(e, dv7.m1);
                break;
            default:
                whd whdVar2 = (whd) h55Var;
                gid gidVar2 = (gid) whdVar2.k();
                zhd zhdVar2 = new zhd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = whdVar2.F;
                Parcel e2 = gidVar2.e();
                int i2 = thd.a;
                e2.writeStrongBinder(zhdVar2);
                thd.c(e2, googleSignInOptions2);
                gidVar2.f(e2, dv7.n1);
                break;
        }
    }
}
