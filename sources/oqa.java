// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class oqa implements xjf {
    public final /* synthetic */ bta a;
    public final /* synthetic */ long b;
    public final /* synthetic */ o11 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ kxc e;
    public final /* synthetic */ bvd f;
    public final /* synthetic */ mz4 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ oqa(bta btaVar, long j, o11 o11Var, long j2, kxc kxcVar, bvd bvdVar, mz4 mz4Var, boolean z, String str) {
        this.a = btaVar;
        this.b = j;
        this.c = o11Var;
        this.d = j2;
        this.e = kxcVar;
        this.f = bvdVar;
        this.g = mz4Var;
        this.h = z;
        this.i = str;
    }

    @Override // xjf
    public final void a(Object obj) {
        ird irdVar = (ird) obj;
        long max = Math.max(0L, this.b) + irdVar.amount;
        bta btaVar = this.a;
        long C = c.F(btaVar.a).C();
        o11 o11Var = this.c;
        if (C < max) {
            o11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, btaVar.K0, btaVar.getContext());
            String M0 = md6.M0(2131742409, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.V(null, null, 2131742408, c.t(max, false));
            alertDialog$Builder.g(md6.M0(2131742407, null), null);
            alertDialog$Builder.j(md6.M0(2131742251, null), new spa(btaVar, (byte) 2));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        w8d b2 = j > 0 ? rd7.w1(btaVar.a).b2(Long.valueOf(j)) : null;
        final long e = yhf.h(btaVar.a).e();
        final kxc kxcVar = this.e;
        final dsb b = vci.b(kxcVar);
        final int i = btaVar.a;
        c F = c.F(i);
        rq6 rq6Var = new rq6((Object) btaVar, (Object) o11Var, (Object) this.g, (byte) 17);
        final boolean z = this.h;
        final String str = this.i;
        F.j(b2, this.f, irdVar, rq6Var, j != e ? z ? null : new xjf() { // from class: zqa
            @Override // xjf
            public final void a(Object obj2) {
                Boolean bool = (Boolean) obj2;
                if (bool.booleanValue()) {
                    nva.v(i, false).M(e);
                }
                boolean booleanValue = bool.booleanValue();
                String str2 = str;
                pm.h3(new y9a((Object) null, b, booleanValue ? pm.X2(md6.a0(null, null, 2131749764, str2, pth.s(j))) : md6.a0(null, null, 2131749484, str2), (byte) 17));
            }
        } : new xjf() { // from class: ara
            @Override // xjf
            public final void a(Object obj2) {
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                dsb dsbVar = b;
                if (!booleanValue) {
                    if (z) {
                        return;
                    }
                    pm.h3(new y9a((Object) null, dsbVar, md6.a0(null, null, 2131749484, str), (byte) 17));
                } else {
                    int i2 = i;
                    nva v = nva.v(i2, false);
                    long j2 = e;
                    v.M(j2);
                    ww7.z(i2, kxcVar.slug, false, null);
                    pm.h3(new y9a(new uc6((byte) 4, j2), dsbVar, md6.M0(2131749980, null), (byte) 17));
                }
            }
        });
    }
}
