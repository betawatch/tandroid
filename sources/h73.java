// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class h73 extends e9a {
    public final /* synthetic */ ec9 f2;
    public final /* synthetic */ e g2;
    public final /* synthetic */ l73 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h73(l73 l73Var, e eVar, Context context, int i, boolean z, ewb ewbVar, ec9 ec9Var, e eVar2) {
        super(eVar, context, false, null, i, z, ewbVar, 16);
        this.h2 = l73Var;
        this.f2 = ec9Var;
        this.g2 = eVar2;
    }

    @Override // e9a
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override // e9a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        f6a f6aVar = this.h2.c;
        ec9 ec9Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !ec9Var.B0 && ec9Var.getWindowType() != 13 && !djc.h(eVar.getCurrentAccount()).p()) {
            try {
                f6aVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new m41(f6aVar, null).r(document, am.V2(jh6.M0(2131743435, null)), jh6.M0(2131746693, null), new je2(this, (byte) 25)).j();
            return;
        }
        if (l == null && document == null) {
            return;
        }
        if (document != null) {
            pm.g(djc.t0).e(document);
        }
        long longValue = l == null ? document.id : l.longValue();
        sc9 sc9Var = new sc9();
        sc9Var.g = longValue;
        sc9Var.h = longValue;
        ec9Var.i(view, sc9Var, false);
        am.w1(f6aVar);
    }

    @Override // e9a
    public final void p() {
        l73 l73Var = this.h2;
        if (l73Var.w) {
            return;
        }
        l73Var.w = true;
        if (!l73Var.d) {
            l73Var.b.updateViewLayout(l73Var.c, l73Var.b(true));
        }
        e eVar = this.g2;
        if (eVar instanceof hw1) {
            ((hw1) eVar).fa();
        }
        ec9 ec9Var = this.f2;
        if (ec9Var.getDelegate() != null) {
            ec9Var.getDelegate().o();
        }
    }

    @Override // e9a
    public final void q(n8a n8aVar, sc9 sc9Var) {
        this.f2.i(n8aVar, sc9Var, false);
        am.w1(this.h2.c);
    }

    @Override // e9a
    public final boolean t() {
        ec9 ec9Var = this.f2;
        if (ec9Var.getDelegate() != null) {
            return ec9Var.getDelegate().o();
        }
        return false;
    }
}
