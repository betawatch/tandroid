// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi5 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ a38 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLMethod g;

    public /* synthetic */ pi5(pl5 pl5Var, long j, df[] dfVarArr, TLRPC.User user, boolean z, igd igdVar) {
        this.d = pl5Var;
        this.b = j;
        this.e = dfVarArr;
        this.f = user;
        this.c = z;
        this.g = igdVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLMethod tLMethod = this.g;
        Object obj = this.f;
        Object obj2 = this.e;
        a38 a38Var = this.d;
        switch (b) {
            case 0:
                pl5 pl5Var = (pl5) a38Var;
                df[] dfVarArr = (df[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                igd igdVar = (igd) tLMethod;
                long j = this.b;
                if (tLObject == null) {
                    an.h3(new mv0(pl5Var, dfVarArr, this.c, tL_error, j, igdVar));
                    break;
                } else {
                    kq7.w1(pl5Var.m1.a).f4((TLRPC.Updates) tLObject, false);
                    an.h3(new sn7((Object) pl5Var, j, (Object) dfVarArr, (Object) user, (byte) 11));
                    break;
                }
            default:
                kq7 kq7Var = (kq7) a38Var;
                b31 b31Var = (b31) obj2;
                e eVar = (e) obj;
                hyc hycVar = (hyc) tLMethod;
                if (tL_error != null) {
                    an.h3(new io7((Object) kq7Var, (Object) tL_error, (Object) eVar, (Object) hycVar, this.c, (byte) 0));
                    break;
                } else {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    an.i3(new bl7(kq7Var, this.b, (byte) 17), 1000L);
                    if (b31Var != null) {
                        an.h3(b31Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ pi5(kq7 kq7Var, long j, b31 b31Var, e eVar, hyc hycVar, boolean z) {
        this.d = kq7Var;
        this.b = j;
        this.e = b31Var;
        this.f = eVar;
        this.g = hycVar;
        this.c = z;
    }
}
