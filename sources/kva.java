// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class kva implements yjf {
    public final /* synthetic */ zxa a;
    public final /* synthetic */ long b;
    public final /* synthetic */ t11 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ nxc e;
    public final /* synthetic */ wud f;
    public final /* synthetic */ i15 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ kva(zxa zxaVar, long j, t11 t11Var, long j2, nxc nxcVar, wud wudVar, i15 i15Var, boolean z, String str) {
        this.a = zxaVar;
        this.b = j;
        this.c = t11Var;
        this.d = j2;
        this.e = nxcVar;
        this.f = wudVar;
        this.g = i15Var;
        this.h = z;
        this.i = str;
    }

    @Override // yjf
    public final void a(Object obj) {
        drd drdVar = (drd) obj;
        long max = Math.max(0L, this.b) + drdVar.amount;
        zxa zxaVar = this.a;
        long C = c.F(zxaVar.a).C();
        t11 t11Var = this.c;
        if (C < max) {
            t11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zxaVar.K0, zxaVar.getContext());
            String M0 = rf6.M0(2131742471, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.V(null, null, 2131742470, c.t(max, false));
            alertDialog$Builder.g(rf6.M0(2131742469, null), null);
            alertDialog$Builder.j(rf6.M0(2131742313, null), new nua(zxaVar, (byte) 2));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        s8d b2 = j > 0 ? gg7.w1(zxaVar.a).b2(Long.valueOf(j)) : null;
        final long e = zhf.h(zxaVar.a).e();
        final nxc nxcVar = this.e;
        final TLRPC.Document b = roe.b(nxcVar);
        final int i = zxaVar.a;
        c F = c.F(i);
        av6 av6Var = new av6((Object) zxaVar, (Object) t11Var, (Object) this.g, (byte) 17);
        final boolean z = this.h;
        final String str = this.i;
        F.j(b2, this.f, drdVar, av6Var, j != e ? z ? null : new yjf() { // from class: vva
            @Override // yjf
            public final void a(Object obj2) {
                Boolean bool = (Boolean) obj2;
                if (bool.booleanValue()) {
                    l0b.v(i, false).M(e);
                }
                boolean booleanValue = bool.booleanValue();
                String str2 = str;
                pm.h3(new lea((Object) null, b, booleanValue ? pm.X2(rf6.a0(null, null, 2131749764, str2, nth.s(j))) : rf6.a0(null, null, 2131749484, str2), (byte) 18));
            }
        } : new yjf() { // from class: wva
            @Override // yjf
            public final void a(Object obj2) {
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                TLRPC.Document document = b;
                if (!booleanValue) {
                    if (z) {
                        return;
                    }
                    pm.h3(new lea((Object) null, document, rf6.a0(null, null, 2131749484, str), (byte) 18));
                } else {
                    int i2 = i;
                    l0b v = l0b.v(i2, false);
                    long j2 = e;
                    v.M(j2);
                    mz7.z(i2, nxcVar.slug, false, null);
                    pm.h3(new lea(new ze6((byte) 4, j2), document, rf6.M0(2131749980, null), (byte) 18));
                }
            }
        });
    }
}
