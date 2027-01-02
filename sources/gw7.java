// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gw7 implements qjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ xjf c;
    public final /* synthetic */ kxc d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long g;
    public final /* synthetic */ h1d h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ ave j;
    public final /* synthetic */ d41 k;
    public final /* synthetic */ long l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Runnable o;
    public final /* synthetic */ Object p;

    public /* synthetic */ gw7(xjf xjfVar, long j, long j2, Context context, int i, ave aveVar, kxc kxcVar, long j3, h1d h1dVar, boolean z, d41 d41Var, Runnable runnable, Runnable runnable2, xs8 xs8Var, cqa cqaVar) {
        this.c = xjfVar;
        this.b = j;
        this.g = j2;
        this.e = context;
        this.f = i;
        this.j = aveVar;
        this.d = kxcVar;
        this.l = j3;
        this.h = h1dVar;
        this.i = z;
        this.k = d41Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = xs8Var;
        this.p = cqaVar;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.p;
        Runnable runnable = this.o;
        Object obj4 = this.n;
        Object obj5 = this.m;
        long j = this.b;
        switch (b) {
            case 0:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                xs8 xs8Var = (xs8) runnable;
                cqa cqaVar = (cqa) obj3;
                Long l = (Long) obj;
                Boolean bool = Boolean.FALSE;
                xjf xjfVar = this.c;
                xjfVar.a(bool);
                long longValue = l.longValue();
                long j2 = this.g;
                Context context = this.e;
                int i = this.f;
                ave aveVar = this.j;
                if (longValue > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue2 = l.longValue();
                    jw7 jw7Var = new jw7(context, i, this.d, this.l, this.h, this.i, aveVar, xjfVar, this.k, runnable2, runnable3, xs8Var, cqaVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
                    String M0 = md6.M0(2131749165, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = pm.X2(md6.a0(null, null, 2131749166, md6.a0(null, null, 2131749483, c.u(longValue2, false))));
                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                    alertDialog$Builder.j(md6.M0(2131746276, null), new wu0(longValue2, xjfVar, i, j2, jw7Var));
                    alertDialog$Builder.o();
                    break;
                } else {
                    vv7.U0(context, i, aveVar, j2, 2131749475);
                    break;
                }
            default:
                vv7 vv7Var = (vv7) obj5;
                lqa lqaVar = (lqa) obj4;
                mqa mqaVar = (mqa) runnable;
                nqa nqaVar = (nqa) obj3;
                x55 x55Var = (x55) obj;
                bvb bvbVar = (bvb) obj2;
                xjf xjfVar2 = this.c;
                if (x55Var != null && x55Var.b == j) {
                    xjfVar2.a(x55Var);
                    break;
                } else {
                    xjfVar2.a(null);
                    Context context2 = this.e;
                    int i2 = this.f;
                    ave aveVar2 = this.j;
                    if (x55Var == null && (bvbVar == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(bvbVar.text))) {
                        ww7.y(context2, i2, aveVar2, vv7Var.j(), bvbVar, this.l);
                        break;
                    } else {
                        vv7Var.dismiss();
                        String M02 = md6.M0(2131749287, null);
                        kxc kxcVar = this.d;
                        ww7.x(kxcVar, M02, null);
                        ww7.e(context2, i2, kxcVar, this.g, this.h, this.i, aveVar2, lqaVar, this.k, mqaVar, nqaVar);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ gw7(long j, xjf xjfVar, vv7 vv7Var, kxc kxcVar, Context context, int i, long j2, h1d h1dVar, boolean z, ave aveVar, lqa lqaVar, d41 d41Var, mqa mqaVar, nqa nqaVar, long j3) {
        this.b = j;
        this.c = xjfVar;
        this.m = vv7Var;
        this.d = kxcVar;
        this.e = context;
        this.f = i;
        this.g = j2;
        this.h = h1dVar;
        this.i = z;
        this.j = aveVar;
        this.n = lqaVar;
        this.k = d41Var;
        this.o = mqaVar;
        this.p = nqaVar;
        this.l = j3;
    }
}
