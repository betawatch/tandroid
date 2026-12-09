// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ln9 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new ln9());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        mn9 mn9Var = (mn9) view;
        vl0 vl0Var = (vl0) sgcVar.H;
        sp9 sp9Var = (sp9) sgcVar.I;
        yn9 yn9Var = mn9Var.d;
        boolean z2 = mn9Var.f != vl0Var;
        mn9Var.f = vl0Var;
        mn9Var.h = sp9Var;
        TL_iv.PageBlock pageBlock = vl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            mn9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = hu9.r(pageblockdetails.title, null, true);
            if (!vl0Var.s) {
                vl0Var.s = true;
                vl0Var.r = r.length() == 0 || (hu9.q(0, r.length(), r) & 1) != 0;
            }
            yn9Var.setAutoBold(vl0Var.r);
            if (z2 || !String.valueOf(yn9Var.getText()).equals(hu9.l(pageblockdetails.title))) {
                yn9Var.setTextSilently(r);
                yn9Var.f();
            }
        }
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new mn9(context, iwbVar);
    }

    @Override // rgc
    public final boolean f() {
        return false;
    }
}
