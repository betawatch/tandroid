// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s93 extends pia {
    public final /* synthetic */ wk9 i2;
    public final /* synthetic */ e j2;
    public final /* synthetic */ w93 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s93(w93 w93Var, e eVar, Context context, int i, boolean z, bqd bqdVar, wk9 wk9Var, e eVar2) {
        super(eVar, context, false, null, i, z, bqdVar, 16);
        this.k2 = w93Var;
        this.i2 = wk9Var;
        this.j2 = eVar2;
    }

    @Override // pia
    public final void k() {
        this.k2.a.invalidate();
    }

    @Override // pia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        qfa qfaVar = this.k2.c;
        wk9 wk9Var = this.i2;
        e eVar = this.j2;
        if (eVar != null && !wk9Var.E0 && wk9Var.getWindowType() != 13 && !aee.h(eVar.getCurrentAccount()).p()) {
            try {
                qfaVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new w51(qfaVar, null).r(document, an.X2(oo6.M0(2131743310, null)), oo6.M0(2131746599, null), new wc2(this, (byte) 27)).j();
            return;
        }
        if (l == null && document == null) {
            return;
        }
        if (document != null) {
            pn.g(aee.w0).e(document);
        }
        long longValue = l == null ? document.id : l.longValue();
        kl9 kl9Var = new kl9();
        kl9Var.g = longValue;
        kl9Var.h = longValue;
        wk9Var.i(view, kl9Var, false);
        an.x1(qfaVar);
    }

    @Override // pia
    public final void o() {
        w93 w93Var = this.k2;
        if (w93Var.w) {
            return;
        }
        w93Var.w = true;
        if (!w93Var.d) {
            w93Var.b.updateViewLayout(w93Var.c, w93Var.b(true));
        }
        e eVar = this.j2;
        if (eVar instanceof qx1) {
            ((qx1) eVar).pa();
        }
        wk9 wk9Var = this.i2;
        if (wk9Var.getDelegate() != null) {
            wk9Var.getDelegate().S();
        }
    }

    @Override // pia
    public final void p(zha zhaVar, kl9 kl9Var) {
        this.i2.i(zhaVar, kl9Var, false);
        an.x1(this.k2.c);
    }

    @Override // pia
    public final boolean s() {
        wk9 wk9Var = this.i2;
        if (wk9Var.getDelegate() != null) {
            return wk9Var.getDelegate().S();
        }
        return false;
    }
}
