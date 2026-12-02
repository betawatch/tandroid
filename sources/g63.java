// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class g63 extends i6a {
    public final /* synthetic */ a99 f2;
    public final /* synthetic */ e g2;
    public final /* synthetic */ k63 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g63(k63 k63Var, e eVar, Context context, int i, boolean z, atb atbVar, a99 a99Var, e eVar2) {
        super(eVar, context, false, null, i, z, atbVar, 16);
        this.h2 = k63Var;
        this.f2 = a99Var;
        this.g2 = eVar2;
    }

    @Override // i6a
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override // i6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        rt rtVar = this.h2.c;
        a99 a99Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !a99Var.B0 && a99Var.getWindowType() != 13 && !dgc.h(eVar.getCurrentAccount()).p()) {
            try {
                rtVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new p31(rtVar, null).r(document, gl.T2(ue6.M0(2131743503, null)), ue6.M0(2131746749, null), new od2(this, (byte) 25)).j();
            return;
        }
        if (l == null && document == null) {
            return;
        }
        if (document != null) {
            vl.g(dgc.t0).e(document);
        }
        long longValue = l == null ? document.id : l.longValue();
        o99 o99Var = new o99();
        o99Var.g = longValue;
        o99Var.h = longValue;
        a99Var.i(view, o99Var, false);
        gl.u1(rtVar);
    }

    @Override // i6a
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
            ((ov1) eVar).ea();
        }
        a99 a99Var = this.f2;
        if (a99Var.getDelegate() != null) {
            a99Var.getDelegate().l();
        }
    }

    @Override // i6a
    public final void q(r5a r5aVar, o99 o99Var) {
        this.f2.i(r5aVar, o99Var, false);
        gl.u1(this.h2.c);
    }

    @Override // i6a
    public final boolean t() {
        a99 a99Var = this.f2;
        if (a99Var.getDelegate() != null) {
            return a99Var.getDelegate().l();
        }
        return false;
    }
}
