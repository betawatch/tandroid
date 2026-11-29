// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class h63 extends g4a {
    public final /* synthetic */ x69 f2;
    public final /* synthetic */ e g2;
    public final /* synthetic */ l63 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h63(l63 l63Var, e eVar, Context context, int i, boolean z, wqb wqbVar, x69 x69Var, e eVar2) {
        super(eVar, context, false, null, i, z, wqbVar, 16);
        this.h2 = l63Var;
        this.f2 = x69Var;
        this.g2 = eVar2;
    }

    @Override // g4a
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override // g4a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        su suVar = this.h2.c;
        x69 x69Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !x69Var.B0 && x69Var.getWindowType() != 13 && !aec.h(eVar.getCurrentAccount()).p()) {
            try {
                suVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new d41(suVar, null).r(document, hm.S2(nd6.M0(2131743484, null)), nd6.M0(2131746730, null), new rd2(this, (byte) 25)).j();
            return;
        }
        if (l == null && document == null) {
            return;
        }
        if (document != null) {
            wm.g(aec.t0).e(document);
        }
        long longValue = l == null ? document.id : l.longValue();
        l79 l79Var = new l79();
        l79Var.g = longValue;
        l79Var.h = longValue;
        x69Var.i(view, l79Var, false);
        hm.t1(suVar);
    }

    @Override // g4a
    public final void p() {
        l63 l63Var = this.h2;
        if (l63Var.w) {
            return;
        }
        l63Var.w = true;
        if (!l63Var.d) {
            l63Var.b.updateViewLayout(l63Var.c, l63Var.b(true));
        }
        e eVar = this.g2;
        if (eVar instanceof zv1) {
            ((zv1) eVar).fa();
        }
        x69 x69Var = this.f2;
        if (x69Var.getDelegate() != null) {
            x69Var.getDelegate().c();
        }
    }

    @Override // g4a
    public final void q(p3a p3aVar, l79 l79Var) {
        this.f2.i(p3aVar, l79Var, false);
        hm.t1(this.h2.c);
    }

    @Override // g4a
    public final boolean t() {
        x69 x69Var = this.f2;
        if (x69Var.getDelegate() != null) {
            return x69Var.getDelegate().c();
        }
        return false;
    }
}
