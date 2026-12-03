// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class al9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new al9());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        bl9 bl9Var = (bl9) view;
        kl0 kl0Var = (kl0) cecVar.H;
        gn9 gn9Var = (gn9) cecVar.I;
        nl9 nl9Var = bl9Var.d;
        boolean z2 = bl9Var.f != kl0Var;
        bl9Var.f = kl0Var;
        bl9Var.h = gn9Var;
        TL_iv.PageBlock pageBlock = kl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            bl9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = wr9.r(pageblockdetails.title, null, true);
            if (!kl0Var.s) {
                kl0Var.s = true;
                kl0Var.r = r.length() == 0 || (wr9.q(0, r.length(), r) & 1) != 0;
            }
            nl9Var.setAutoBold(kl0Var.r);
            if (z2 || !String.valueOf(nl9Var.getText()).equals(wr9.l(pageblockdetails.title))) {
                nl9Var.setTextSilently(r);
                nl9Var.f();
            }
        }
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new bl9(context, stbVar);
    }

    @Override // bec
    public final boolean f() {
        return false;
    }
}
