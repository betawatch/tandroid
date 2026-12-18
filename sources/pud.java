// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pud extends fi0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pud(esd esdVar, byte b) {
        super(j60.a, esdVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, gi0
    public final /* bridge */ /* synthetic */ void a(eu9 eu9Var) {
        a(eu9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ eu9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // fi0
    public final void n(oa5 oa5Var) {
        switch (this.q) {
            case 0:
                jud judVar = (jud) oa5Var;
                tud tudVar = (tud) judVar.k();
                mud mudVar = new mud(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = judVar.F;
                Parcel e = tudVar.e();
                int i = gud.a;
                e.writeStrongBinder(mudVar);
                gud.c(e, googleSignInOptions);
                tudVar.f(e, v18.m1);
                break;
            default:
                jud judVar2 = (jud) oa5Var;
                tud tudVar2 = (tud) judVar2.k();
                mud mudVar2 = new mud(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = judVar2.F;
                Parcel e2 = tudVar2.e();
                int i2 = gud.a;
                e2.writeStrongBinder(mudVar2);
                gud.c(e2, googleSignInOptions2);
                tudVar2.f(e2, v18.n1);
                break;
        }
    }
}
