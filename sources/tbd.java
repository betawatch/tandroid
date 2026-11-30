// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tbd extends jg0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tbd(l9d l9dVar, byte b) {
        super(p40.a, l9dVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, kg0
    public final /* bridge */ /* synthetic */ void a(sg9 sg9Var) {
        a(sg9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ sg9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // jg0
    public final void n(a15 a15Var) {
        switch (this.q) {
            case 0:
                nbd nbdVar = (nbd) a15Var;
                xbd xbdVar = (xbd) nbdVar.k();
                qbd qbdVar = new qbd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = nbdVar.F;
                Parcel e = xbdVar.e();
                int i = kbd.a;
                e.writeStrongBinder(qbdVar);
                kbd.c(e, googleSignInOptions);
                xbdVar.f(e, ep7.m1);
                break;
            default:
                nbd nbdVar2 = (nbd) a15Var;
                xbd xbdVar2 = (xbd) nbdVar2.k();
                qbd qbdVar2 = new qbd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = nbdVar2.F;
                Parcel e2 = xbdVar2.e();
                int i2 = kbd.a;
                e2.writeStrongBinder(qbdVar2);
                kbd.c(e2, googleSignInOptions2);
                xbdVar2.f(e2, ep7.n1);
                break;
        }
    }
}
