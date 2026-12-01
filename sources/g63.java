// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class g63 extends h6a {
    public final /* synthetic */ y89 f2;
    public final /* synthetic */ e g2;
    public final /* synthetic */ k63 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g63(k63 k63Var, e eVar, Context context, int i, boolean z, ysb ysbVar, y89 y89Var, e eVar2) {
        super(eVar, context, false, null, i, z, ysbVar, 16);
        this.h2 = k63Var;
        this.f2 = y89Var;
        this.g2 = eVar2;
    }

    @Override // h6a
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override // h6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        rt rtVar = this.h2.c;
        y89 y89Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !y89Var.B0 && y89Var.getWindowType() != 13 && !bgc.h(eVar.getCurrentAccount()).p()) {
            try {
                rtVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new p31(rtVar, null).r(document, gl.T2(ve6.M0(2131743508, null)), ve6.M0(2131746754, null), new od2(this, (byte) 25)).j();
            return;
        }
        if (l == null && document == null) {
            return;
        }
        if (document != null) {
            vl.g(bgc.t0).e(document);
        }
        long longValue = l == null ? document.id : l.longValue();
        m99 m99Var = new m99();
        m99Var.g = longValue;
        m99Var.h = longValue;
        y89Var.i(view, m99Var, false);
        gl.u1(rtVar);
    }

    @Override // h6a
    public final void p() {
        k63 k63Var = this.h2;
        if (k63Var.w) {
            return;
        }
        k63Var.w = true;
        if (!k63Var.d) {
            k63Var.b.updateViewLayout(k63Var.c, k63Var.b(true));
        }
        e eVar = this.g2;
        if (eVar instanceof ov1) {
            ((ov1) eVar).da();
        }
        y89 y89Var = this.f2;
        if (y89Var.getDelegate() != null) {
            y89Var.getDelegate().l();
        }
    }

    @Override // h6a
    public final void q(q5a q5aVar, m99 m99Var) {
        this.f2.i(q5aVar, m99Var, false);
        gl.u1(this.h2.c);
    }

    @Override // h6a
    public final boolean t() {
        y89 y89Var = this.f2;
        if (y89Var.getDelegate() != null) {
            return y89Var.getDelegate().l();
        }
        return false;
    }
}
