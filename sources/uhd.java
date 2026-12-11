// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class uhd extends th0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uhd(mfd mfdVar, byte b) {
        super(x50.a, mfdVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, uh0
    public final /* bridge */ /* synthetic */ void a(wl9 wl9Var) {
        a(wl9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ wl9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // th0
    public final void n(h55 h55Var) {
        switch (this.q) {
            case 0:
                ohd ohdVar = (ohd) h55Var;
                yhd yhdVar = (yhd) ohdVar.k();
                rhd rhdVar = new rhd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = ohdVar.F;
                Parcel e = yhdVar.e();
                int i = lhd.a;
                e.writeStrongBinder(rhdVar);
                lhd.c(e, googleSignInOptions);
                yhdVar.f(e, ru7.m1);
                break;
            default:
                ohd ohdVar2 = (ohd) h55Var;
                yhd yhdVar2 = (yhd) ohdVar2.k();
                rhd rhdVar2 = new rhd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = ohdVar2.F;
                Parcel e2 = yhdVar2.e();
                int i2 = lhd.a;
                e2.writeStrongBinder(rhdVar2);
                lhd.c(e2, googleSignInOptions2);
                yhdVar2.f(e2, ru7.n1);
                break;
        }
    }
}
