// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class al9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new al9());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        bl9 bl9Var = (bl9) view;
        jl0 jl0Var = (jl0) cecVar.H;
        hn9 hn9Var = (hn9) cecVar.I;
        nl9 nl9Var = bl9Var.d;
        boolean z2 = bl9Var.f != jl0Var;
        bl9Var.f = jl0Var;
        bl9Var.h = hn9Var;
        TL_iv.PageBlock pageBlock = jl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            bl9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = wr9.r(pageblockdetails.title, null, true);
            if (!jl0Var.s) {
                jl0Var.s = true;
                jl0Var.r = r.length() == 0 || (wr9.q(0, r.length(), r) & 1) != 0;
            }
            nl9Var.setAutoBold(jl0Var.r);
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
