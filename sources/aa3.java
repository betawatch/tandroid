// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class aa3 extends xia {
    public final /* synthetic */ bl9 i2;
    public final /* synthetic */ e j2;
    public final /* synthetic */ ea3 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa3(ea3 ea3Var, e eVar, Context context, int i, boolean z, z6c z6cVar, bl9 bl9Var, e eVar2) {
        super(eVar, context, false, null, i, z, z6cVar, 16);
        this.k2 = ea3Var;
        this.i2 = bl9Var;
        this.j2 = eVar2;
    }

    @Override // xia
    public final void k() {
        this.k2.a.invalidate();
    }

    @Override // xia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        xfa xfaVar = this.k2.c;
        bl9 bl9Var = this.i2;
        e eVar = this.j2;
        if (eVar != null && !bl9Var.E0 && bl9Var.getWindowType() != 13 && !yuc.h(eVar.getCurrentAccount()).p()) {
            try {
                xfaVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new b61(xfaVar, null).r(document, cn.W2(uo6.M0(2131743310, null)), uo6.M0(2131746599, null), new dd2(this, (byte) 27)).j();
            return;
        }
        if (l == null && document == null) {
            return;
        }
        if (document != null) {
            rn.g(yuc.w0).e(document);
        }
        long longValue = l == null ? document.id : l.longValue();
        pl9 pl9Var = new pl9();
        pl9Var.g = longValue;
        pl9Var.h = longValue;
        bl9Var.i(view, pl9Var, false);
        cn.x1(xfaVar);
    }

    @Override // xia
    public final void o() {
        ea3 ea3Var = this.k2;
        if (ea3Var.w) {
            return;
        }
        ea3Var.w = true;
        if (!ea3Var.d) {
            ea3Var.b.updateViewLayout(ea3Var.c, ea3Var.b(true));
        }
        e eVar = this.j2;
        if (eVar instanceof wx1) {
            ((wx1) eVar).ma();
        }
        bl9 bl9Var = this.i2;
        if (bl9Var.getDelegate() != null) {
            bl9Var.getDelegate().A();
        }
    }

    @Override // xia
    public final void p(gia giaVar, pl9 pl9Var) {
        this.i2.i(giaVar, pl9Var, false);
        cn.x1(this.k2.c);
    }

    @Override // xia
    public final boolean s() {
        bl9 bl9Var = this.i2;
        if (bl9Var.getDelegate() != null) {
            return bl9Var.getDelegate().A();
        }
        return false;
    }
}
