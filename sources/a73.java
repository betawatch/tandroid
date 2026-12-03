// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class a73 extends y6a {
    public final /* synthetic */ s99 f2;
    public final /* synthetic */ e g2;
    public final /* synthetic */ e73 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a73(e73 e73Var, e eVar, Context context, int i, boolean z, stb stbVar, s99 s99Var, e eVar2) {
        super(eVar, context, false, null, i, z, stbVar, 16);
        this.h2 = e73Var;
        this.f2 = s99Var;
        this.g2 = eVar2;
    }

    @Override // y6a
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override // y6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        fu fuVar = this.h2.c;
        s99 s99Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !s99Var.B0 && s99Var.getWindowType() != 13 && !ygc.h(eVar.getCurrentAccount()).p()) {
            try {
                fuVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new c41(fuVar, null).r(document, pl.U2(qf6.M0(2131743500, null)), qf6.M0(2131746749, null), new ce2(this, (byte) 25)).j();
            return;
        }
        if (l == null && document == null) {
            return;
        }
        if (document != null) {
            em.g(ygc.t0).e(document);
        }
        long longValue = l == null ? document.id : l.longValue();
        ga9 ga9Var = new ga9();
        ga9Var.g = longValue;
        ga9Var.h = longValue;
        s99Var.i(view, ga9Var, false);
        pl.v1(fuVar);
    }

    @Override // y6a
    public final void p() {
        e73 e73Var = this.h2;
        if (e73Var.w) {
            return;
        }
        e73Var.w = true;
        if (!e73Var.d) {
            e73Var.b.updateViewLayout(e73Var.c, e73Var.b(true));
        }
        e eVar = this.g2;
        if (eVar instanceof cw1) {
            ((cw1) eVar).ea();
        }
        s99 s99Var = this.f2;
        if (s99Var.getDelegate() != null) {
            s99Var.getDelegate().m();
        }
    }

    @Override // y6a
    public final void q(h6a h6aVar, ga9 ga9Var) {
        this.f2.i(h6aVar, ga9Var, false);
        pl.v1(this.h2.c);
    }

    @Override // y6a
    public final boolean t() {
        s99 s99Var = this.f2;
        if (s99Var.getDelegate() != null) {
            return s99Var.getDelegate().m();
        }
        return false;
    }
}
