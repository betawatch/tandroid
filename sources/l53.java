// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l53 extends f5a {
    public final /* synthetic */ w79 f2;
    public final /* synthetic */ e g2;
    public final /* synthetic */ p53 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l53(p53 p53Var, e eVar, Context context, int i, boolean z, trb trbVar, w79 w79Var, e eVar2) {
        super(eVar, context, false, null, i, z, trbVar, 16);
        this.h2 = p53Var;
        this.f2 = w79Var;
        this.g2 = eVar2;
    }

    @Override // f5a
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override // f5a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        st stVar = this.h2.c;
        w79 w79Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !w79Var.B0 && w79Var.getWindowType() != 13 && !wec.h(eVar.getCurrentAccount()).p()) {
            try {
                stVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new e31(stVar, null).r(document, hl.T2(xd6.M0(2131743508, null)), xd6.M0(2131746754, null), new fe2(this, (byte) 23)).j();
            return;
        }
        if (l == null && document == null) {
            return;
        }
        if (document != null) {
            wl.g(wec.t0).e(document);
        }
        long longValue = l == null ? document.id : l.longValue();
        k89 k89Var = new k89();
        k89Var.g = longValue;
        k89Var.h = longValue;
        w79Var.i(view, k89Var, false);
        hl.u1(stVar);
    }

    @Override // f5a
    public final void p() {
        p53 p53Var = this.h2;
        if (p53Var.w) {
            return;
        }
        p53Var.w = true;
        if (!p53Var.d) {
            p53Var.b.updateViewLayout(p53Var.c, p53Var.b(true));
        }
        e eVar = this.g2;
        if (eVar instanceof cv1) {
            ((cv1) eVar).da();
        }
        w79 w79Var = this.f2;
        if (w79Var.getDelegate() != null) {
            w79Var.getDelegate().c();
        }
    }

    @Override // f5a
    public final void q(o4a o4aVar, k89 k89Var) {
        this.f2.i(o4aVar, k89Var, false);
        hl.u1(this.h2.c);
    }

    @Override // f5a
    public final boolean t() {
        w79 w79Var = this.f2;
        if (w79Var.getDelegate() != null) {
            return w79Var.getDelegate().c();
        }
        return false;
    }
}
