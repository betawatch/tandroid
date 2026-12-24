// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class jnd extends th0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jnd(bld bldVar, byte b) {
        super(y50.a, bldVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, uh0
    public final /* bridge */ /* synthetic */ void a(cp9 cp9Var) {
        a(cp9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ cp9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // th0
    public final void n(k65 k65Var) {
        switch (this.q) {
            case 0:
                dnd dndVar = (dnd) k65Var;
                nnd nndVar = (nnd) dndVar.k();
                gnd gndVar = new gnd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = dndVar.F;
                Parcel e = nndVar.e();
                int i = and.a;
                e.writeStrongBinder(gndVar);
                and.c(e, googleSignInOptions);
                nndVar.f(e, xw7.m1);
                break;
            default:
                dnd dndVar2 = (dnd) k65Var;
                nnd nndVar2 = (nnd) dndVar2.k();
                gnd gndVar2 = new gnd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = dndVar2.F;
                Parcel e2 = nndVar2.e();
                int i2 = and.a;
                e2.writeStrongBinder(gndVar2);
                and.c(e2, googleSignInOptions2);
                nndVar2.f(e2, xw7.n1);
                break;
        }
    }
}
