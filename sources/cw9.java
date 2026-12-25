// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class cw9 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new cw9());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        dw9 dw9Var = (dw9) view;
        mn0 mn0Var = (mn0) yrcVar.H;
        iy9 iy9Var = (iy9) yrcVar.I;
        pw9 pw9Var = dw9Var.d;
        boolean z2 = dw9Var.f != mn0Var;
        dw9Var.f = mn0Var;
        dw9Var.h = iy9Var;
        TL_iv.PageBlock pageBlock = mn0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            dw9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = x2a.r(pageblockdetails.title, null, true);
            if (!mn0Var.s) {
                mn0Var.s = true;
                mn0Var.r = r.length() == 0 || (x2a.q(0, r.length(), r) & 1) != 0;
            }
            pw9Var.setAutoBold(mn0Var.r);
            if (z2 || !String.valueOf(pw9Var.getText()).equals(x2a.l(pageblockdetails.title))) {
                pw9Var.setTextSilently(r);
                pw9Var.f();
            }
        }
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new dw9(context, z6cVar);
    }

    @Override // xrc
    public final boolean f() {
        return false;
    }
}
