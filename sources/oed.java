// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class oed extends ug0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oed(gcd gcdVar, byte b) {
        super(z40.a, gcdVar);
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
    public final void n(t25 t25Var) {
        switch (this.q) {
            case 0:
                ied iedVar = (ied) t25Var;
                sed sedVar = (sed) iedVar.k();
                led ledVar = new led(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = iedVar.F;
                Parcel e = sedVar.e();
                int i = fed.a;
                e.writeStrongBinder(ledVar);
                fed.c(e, googleSignInOptions);
                sedVar.f(e, nr7.m1);
                break;
            default:
                ied iedVar2 = (ied) t25Var;
                sed sedVar2 = (sed) iedVar2.k();
                led ledVar2 = new led(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = iedVar2.F;
                Parcel e2 = sedVar2.e();
                int i2 = fed.a;
                e2.writeStrongBinder(ledVar2);
                fed.c(e2, googleSignInOptions2);
                sedVar2.f(e2, nr7.n1);
                break;
        }
    }
}
