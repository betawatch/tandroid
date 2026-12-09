// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class j73 extends m9a {
    public final /* synthetic */ nc9 f2;
    public final /* synthetic */ e g2;
    public final /* synthetic */ n73 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j73(n73 n73Var, e eVar, Context context, int i, boolean z, iwb iwbVar, nc9 nc9Var, e eVar2) {
        super(eVar, context, false, null, i, z, iwbVar, 16);
        this.h2 = n73Var;
        this.f2 = nc9Var;
        this.g2 = eVar2;
    }

    @Override // m9a
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override // m9a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        pu puVar = this.h2.c;
        nc9 nc9Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !nc9Var.B0 && nc9Var.getWindowType() != 13 && !njc.h(eVar.getCurrentAccount()).p()) {
            try {
                puVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new m41(puVar, null).r(document, bm.V2(kh6.M0(2131743449, null)), kh6.M0(2131746701, null), new ab2(this, (byte) 27)).j();
            return;
        }
        if (l == null && document == null) {
            return;
        }
        if (document != null) {
            qm.g(njc.t0).e(document);
        }
        long longValue = l == null ? document.id : l.longValue();
        bd9 bd9Var = new bd9();
        bd9Var.g = longValue;
        bd9Var.h = longValue;
        nc9Var.i(view, bd9Var, false);
        bm.w1(puVar);
    }

    @Override // m9a
    public final void p() {
        n73 n73Var = this.h2;
        if (n73Var.w) {
            return;
        }
        n73Var.w = true;
        if (!n73Var.d) {
            n73Var.b.updateViewLayout(n73Var.c, n73Var.b(true));
        }
        e eVar = this.g2;
        if (eVar instanceof kw1) {
            ((kw1) eVar).ea();
        }
        nc9 nc9Var = this.f2;
        if (nc9Var.getDelegate() != null) {
            nc9Var.getDelegate().o();
        }
    }

    @Override // m9a
    public final void q(u8a u8aVar, bd9 bd9Var) {
        this.f2.i(u8aVar, bd9Var, false);
        bm.w1(this.h2.c);
    }

    @Override // m9a
    public final boolean t() {
        nc9 nc9Var = this.f2;
        if (nc9Var.getDelegate() != null) {
            return nc9Var.getDelegate().o();
        }
        return false;
    }
}
