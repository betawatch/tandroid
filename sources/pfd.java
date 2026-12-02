// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class pfd extends hh0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pfd(gdd gddVar, byte b) {
        super(m50.a, gddVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, ih0
    public final /* bridge */ /* synthetic */ void a(tj9 tj9Var) {
        a(tj9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ tj9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // hh0
    public final void n(n35 n35Var) {
        switch (this.q) {
            case 0:
                jfd jfdVar = (jfd) n35Var;
                tfd tfdVar = (tfd) jfdVar.k();
                mfd mfdVar = new mfd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = jfdVar.F;
                Parcel e = tfdVar.e();
                int i = gfd.a;
                e.writeStrongBinder(mfdVar);
                gfd.c(e, googleSignInOptions);
                tfdVar.f(e, es7.m1);
                break;
            default:
                jfd jfdVar2 = (jfd) n35Var;
                tfd tfdVar2 = (tfd) jfdVar2.k();
                mfd mfdVar2 = new mfd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = jfdVar2.F;
                Parcel e2 = tfdVar2.e();
                int i2 = gfd.a;
                e2.writeStrongBinder(mfdVar2);
                gfd.c(e2, googleSignInOptions2);
                tfdVar2.f(e2, es7.n1);
                break;
        }
    }
}
