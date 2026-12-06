// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jhd extends mh0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jhd(afd afdVar, byte b) {
        super(s50.a, afdVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, nh0
    public final /* bridge */ /* synthetic */ void a(kl9 kl9Var) {
        a(kl9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ kl9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // mh0
    public final void n(c45 c45Var) {
        switch (this.q) {
            case 0:
                dhd dhdVar = (dhd) c45Var;
                nhd nhdVar = (nhd) dhdVar.k();
                ghd ghdVar = new ghd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = dhdVar.F;
                Parcel e = nhdVar.e();
                int i = ahd.a;
                e.writeStrongBinder(ghdVar);
                ahd.c(e, googleSignInOptions);
                nhdVar.f(e, yt7.m1);
                break;
            default:
                dhd dhdVar2 = (dhd) c45Var;
                nhd nhdVar2 = (nhd) dhdVar2.k();
                ghd ghdVar2 = new ghd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = dhdVar2.F;
                Parcel e2 = nhdVar2.e();
                int i2 = ahd.a;
                e2.writeStrongBinder(ghdVar2);
                ahd.c(e2, googleSignInOptions2);
                nhdVar2.f(e2, yt7.n1);
                break;
        }
    }
}
