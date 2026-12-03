// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class er9 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new er9());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        gr9 gr9Var = (gr9) view;
        jl0 jl0Var = (jl0) becVar.H;
        fn9 fn9Var = (fn9) becVar.I;
        ir9 ir9Var = gr9Var.w;
        boolean z2 = true;
        boolean z3 = gr9Var.a != jl0Var;
        gr9Var.a = jl0Var;
        gr9Var.F = fn9Var;
        gr9Var.E = of6.a0;
        gr9Var.c(jl0Var);
        TL_iv.PageBlock pageBlock = jl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockTable) {
            wob wobVar = new wob((TL_iv.pageBlockTable) pageBlock);
            gr9Var.G = wobVar;
            ir9Var.setModel(wobVar);
            LinkedHashSet linkedHashSet = gr9Var.I;
            Objects.requireNonNull(linkedHashSet);
            ir9Var.setSelectionProvider(new ik9(linkedHashSet, (byte) 9));
            gr9Var.A();
            ml9 ml9Var = gr9Var.r;
            jl0 jl0Var2 = gr9Var.a;
            if (jl0Var2 != null) {
                TL_iv.PageBlock pageBlock2 = jl0Var2.b;
                if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                    TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                    TL_iv.RichText richText = pageblocktable.title;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                        pageblocktable.title = richText;
                    }
                    String l = vr9.l(richText);
                    SpannableStringBuilder r = vr9.r(pageblocktable.title, null, true);
                    jl0 jl0Var3 = gr9Var.a;
                    if (!jl0Var3.s) {
                        jl0Var3.s = true;
                        if (r.length() != 0 && (vr9.q(0, r.length(), r) & 1) == 0) {
                            z2 = false;
                        }
                        jl0Var3.r = z2;
                    }
                    ml9Var.setAutoBold(gr9Var.a.r);
                    if (z3 || !String.valueOf(ml9Var.getText()).equals(l)) {
                        ml9Var.setTextSilently(sx3.m(r, ml9Var.getPaint().getFontMetricsInt(), false, null, 0));
                        ml9Var.f();
                    }
                }
            }
            gr9Var.updateColors();
            gr9Var.x.requestLayout();
        }
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        gr9 gr9Var = new gr9(context, rtbVar);
        gr9Var.setBackground(new dm9(wtb.v0(wtb.d6, rtbVar)));
        return gr9Var;
    }

    @Override // aec
    public final boolean f() {
        return false;
    }
}
