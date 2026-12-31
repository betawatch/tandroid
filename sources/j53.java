// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class j53 extends q5a {
    public final /* synthetic */ c99 i2;
    public final /* synthetic */ e j2;
    public final /* synthetic */ n53 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j53(n53 n53Var, e eVar, Context context, int i, boolean z, wue wueVar, c99 c99Var, e eVar2) {
        super(eVar, context, false, null, i, z, wueVar, 16);
        this.k2 = n53Var;
        this.i2 = c99Var;
        this.j2 = eVar2;
    }

    @Override // q5a
    public final void k() {
        this.k2.a.invalidate();
    }

    @Override // q5a
    public final void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num) {
        o2a o2aVar = this.k2.c;
        c99 c99Var = this.i2;
        e eVar = this.j2;
        if (eVar != null && !c99Var.E0 && c99Var.getWindowType() != 13 && !zhf.h(eVar.getCurrentAccount()).p()) {
            try {
                o2aVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new j41(o2aVar, null).r(document, pm.X2(rf6.M0(2131743274, null)), rf6.M0(2131746566, null), new p92(this, (byte) 27)).j();
            return;
        }
        if (l == null && document == null) {
            return;
        }
        if (document != null) {
            en.g(zhf.w0).e(document);
        }
        long longValue = l == null ? document.id : l.longValue();
        p99 p99Var = new p99();
        p99Var.g = longValue;
        p99Var.h = longValue;
        c99Var.i(view, p99Var, false);
        pm.x1(o2aVar);
    }

    @Override // q5a
    public final void o() {
        n53 n53Var = this.k2;
        if (n53Var.w) {
            return;
        }
        n53Var.w = true;
        if (!n53Var.d) {
            n53Var.b.updateViewLayout(n53Var.c, n53Var.b(true));
        }
        e eVar = this.j2;
        if (eVar instanceof wu1) {
            ((wu1) eVar).pa();
        }
        c99 c99Var = this.i2;
        if (c99Var.getDelegate() != null) {
            c99Var.getDelegate().C0();
        }
    }

    @Override // q5a
    public final void p(z4a z4aVar, p99 p99Var) {
        this.i2.i(z4aVar, p99Var, false);
        pm.x1(this.k2.c);
    }

    @Override // q5a
    public final boolean s() {
        c99 c99Var = this.i2;
        if (c99Var.getDelegate() != null) {
            return c99Var.getDelegate().C0();
        }
        return false;
    }
}
