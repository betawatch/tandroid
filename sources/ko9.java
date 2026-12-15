// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class ko9 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new ko9());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        lo9 lo9Var = (lo9) view;
        wl0 wl0Var = (wl0) gicVar.H;
        sq9 sq9Var = (sq9) gicVar.I;
        yo9 yo9Var = lo9Var.d;
        boolean z2 = lo9Var.f != wl0Var;
        lo9Var.f = wl0Var;
        lo9Var.h = sq9Var;
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            lo9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = hv9.r(pageblockdetails.title, null, true);
            if (!wl0Var.s) {
                wl0Var.s = true;
                wl0Var.r = r.length() == 0 || (hv9.q(0, r.length(), r) & 1) != 0;
            }
            yo9Var.setAutoBold(wl0Var.r);
            if (z2 || !String.valueOf(yo9Var.getText()).equals(hv9.l(pageblockdetails.title))) {
                yo9Var.setTextSilently(r);
                yo9Var.f();
            }
        }
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new lo9(context, yxbVar);
    }

    @Override // fic
    public final boolean f() {
        return false;
    }
}
