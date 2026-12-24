// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ca3 extends xja {
    public final /* synthetic */ bm9 i2;
    public final /* synthetic */ e j2;
    public final /* synthetic */ ga3 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca3(ga3 ga3Var, e eVar, Context context, int i, boolean z, h8c h8cVar, bm9 bm9Var, e eVar2) {
        super(eVar, context, false, null, i, z, h8cVar, 16);
        this.k2 = ga3Var;
        this.i2 = bm9Var;
        this.j2 = eVar2;
    }

    @Override // xja
    public final void k() {
        this.k2.a.invalidate();
    }

    @Override // xja
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        wga wgaVar = this.k2.c;
        bm9 bm9Var = this.i2;
        e eVar = this.j2;
        if (eVar != null && !bm9Var.E0 && bm9Var.getWindowType() != 13 && !hwc.h(eVar.getCurrentAccount()).p()) {
            try {
                wgaVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new d61(wgaVar, null).r(document, cn.W2(xo6.M0(2131743307, null)), xo6.M0(2131746596, null), new mg2(this, (byte) 26)).j();
            return;
        }
        if (l == null && document == null) {
            return;
        }
        if (document != null) {
            rn.g(hwc.w0).e(document);
        }
        long longValue = l == null ? document.id : l.longValue();
        pm9 pm9Var = new pm9();
        pm9Var.g = longValue;
        pm9Var.h = longValue;
        bm9Var.i(view, pm9Var, false);
        cn.x1(wgaVar);
    }

    @Override // xja
    public final void o() {
        ga3 ga3Var = this.k2;
        if (ga3Var.w) {
            return;
        }
        ga3Var.w = true;
        if (!ga3Var.d) {
            ga3Var.b.updateViewLayout(ga3Var.c, ga3Var.b(true));
        }
        e eVar = this.j2;
        if (eVar instanceof yx1) {
            ((yx1) eVar).la();
        }
        bm9 bm9Var = this.i2;
        if (bm9Var.getDelegate() != null) {
            bm9Var.getDelegate().A();
        }
    }

    @Override // xja
    public final void p(hja hjaVar, pm9 pm9Var) {
        this.i2.i(hjaVar, pm9Var, false);
        cn.x1(this.k2.c);
    }

    @Override // xja
    public final boolean s() {
        bm9 bm9Var = this.i2;
        if (bm9Var.getDelegate() != null) {
            return bm9Var.getDelegate().A();
        }
        return false;
    }
}
