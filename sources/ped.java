// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ped extends ug0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ped(hcd hcdVar, byte b) {
        super(z40.a, hcdVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, vg0
    public final /* bridge */ /* synthetic */ void a(dj9 dj9Var) {
        a(dj9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ dj9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // ug0
    public final void n(s25 s25Var) {
        switch (this.q) {
            case 0:
                jed jedVar = (jed) s25Var;
                ted tedVar = (ted) jedVar.k();
                med medVar = new med(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = jedVar.F;
                Parcel e = tedVar.e();
                int i = ged.a;
                e.writeStrongBinder(medVar);
                ged.c(e, googleSignInOptions);
                tedVar.f(e, or7.m1);
                break;
            default:
                jed jedVar2 = (jed) s25Var;
                ted tedVar2 = (ted) jedVar2.k();
                med medVar2 = new med(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = jedVar2.F;
                Parcel e2 = tedVar2.e();
                int i2 = ged.a;
                e2.writeStrongBinder(medVar2);
                ged.c(e2, googleSignInOptions2);
                tedVar2.f(e2, or7.n1);
                break;
        }
    }
}
