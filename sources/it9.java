// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class it9 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new it9());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        TL_iv.RichText richText;
        jt9 jt9Var = (jt9) view;
        vl0 vl0Var = (vl0) sgcVar.H;
        ht9 ht9Var = (ht9) sgcVar.I;
        yn9 yn9Var = jt9Var.r;
        jt9Var.a = vl0Var;
        jt9Var.s = ht9Var;
        jt9Var.f(bm.M(16.0f), bm.M(1.0f), bm.M(16.0f), bm.M(8.0f));
        jt9Var.c(vl0Var);
        if (ht9Var != null) {
            richText = (TL_iv.RichText) ((qp9) ht9Var).a.v3.get(Long.valueOf(vl0Var.t));
        } else {
            richText = null;
        }
        if (String.valueOf(yn9Var.getText()).equals(hu9.l(richText))) {
            return;
        }
        yn9Var.setTextSilently(dy3.m(hu9.r(richText, null, true), yn9Var.getPaint().getFontMetricsInt(), false, null, 0));
        yn9Var.f();
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new jt9(context, iwbVar);
    }

    @Override // rgc
    public final boolean f() {
        return false;
    }
}
