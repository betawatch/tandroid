// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni5 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ m28 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLMethod g;

    public /* synthetic */ ni5(nl5 nl5Var, long j, df[] dfVarArr, TLRPC.User user, boolean z, yed yedVar) {
        this.d = nl5Var;
        this.b = j;
        this.e = dfVarArr;
        this.f = user;
        this.c = z;
        this.g = yedVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLMethod tLMethod = this.g;
        Object obj = this.f;
        Object obj2 = this.e;
        m28 m28Var = this.d;
        switch (b) {
            case 0:
                nl5 nl5Var = (nl5) m28Var;
                df[] dfVarArr = (df[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                yed yedVar = (yed) tLMethod;
                long j = this.b;
                if (tLObject == null) {
                    an.h3(new mv0(nl5Var, dfVarArr, this.c, tL_error, j, yedVar));
                    break;
                } else {
                    wp7.w1(nl5Var.m1.a).f4((TLRPC.Updates) tLObject, false);
                    an.h3(new dn7((Object) nl5Var, j, (Object) dfVarArr, (Object) user, (byte) 11));
                    break;
                }
            default:
                wp7 wp7Var = (wp7) m28Var;
                a31 a31Var = (a31) obj2;
                e eVar = (e) obj;
                zwc zwcVar = (zwc) tLMethod;
                if (tL_error != null) {
                    an.h3(new un7((Object) wp7Var, (Object) tL_error, (Object) eVar, (Object) zwcVar, this.c, (byte) 0));
                    break;
                } else {
                    wp7Var.f4((TLRPC.Updates) tLObject, false);
                    an.i3(new mk7(wp7Var, this.b, (byte) 17), 1000L);
                    if (a31Var != null) {
                        an.h3(a31Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ni5(wp7 wp7Var, long j, a31 a31Var, e eVar, zwc zwcVar, boolean z) {
        this.d = wp7Var;
        this.b = j;
        this.e = a31Var;
        this.f = eVar;
        this.g = zwcVar;
        this.c = z;
    }
}
