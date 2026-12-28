// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class qn9 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new qn9());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        rn9 rn9Var = (rn9) view;
        nm0 nm0Var = (nm0) d3fVar.H;
        vp9 vp9Var = (vp9) d3fVar.I;
        do9 do9Var = rn9Var.d;
        boolean z2 = rn9Var.f != nm0Var;
        rn9Var.f = nm0Var;
        rn9Var.h = vp9Var;
        TL_iv.PageBlock pageBlock = nm0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            rn9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = ju9.r(pageblockdetails.title, null, true);
            if (!nm0Var.s) {
                nm0Var.s = true;
                nm0Var.r = r.length() == 0 || (ju9.q(0, r.length(), r) & 1) != 0;
            }
            do9Var.setAutoBold(nm0Var.r);
            if (z2 || !String.valueOf(do9Var.getText()).equals(ju9.l(pageblockdetails.title))) {
                do9Var.setTextSilently(r);
                do9Var.f();
            }
        }
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new rn9(context, wieVar);
    }

    @Override // c3f
    public final boolean f() {
        return false;
    }
}
