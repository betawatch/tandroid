// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class b2a extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new b2a());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        d2a d2aVar = (d2a) view;
        jn0 jn0Var = (jn0) zaeVar.H;
        cy9 cy9Var = (cy9) zaeVar.I;
        f2a f2aVar = d2aVar.w;
        boolean z2 = true;
        boolean z3 = d2aVar.a != jn0Var;
        d2aVar.a = jn0Var;
        d2aVar.I = cy9Var;
        d2aVar.H = oo6.a0;
        d2aVar.c(jn0Var);
        TL_iv.PageBlock pageBlock = jn0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockTable) {
            hld hldVar = new hld((TL_iv.pageBlockTable) pageBlock);
            d2aVar.J = hldVar;
            f2aVar.setModel(hldVar);
            LinkedHashSet linkedHashSet = d2aVar.L;
            Objects.requireNonNull(linkedHashSet);
            f2aVar.setSelectionProvider(new uj9((Object) linkedHashSet, (byte) 13));
            d2aVar.A();
            jw9 jw9Var = d2aVar.r;
            jn0 jn0Var2 = d2aVar.a;
            if (jn0Var2 != null) {
                TL_iv.PageBlock pageBlock2 = jn0Var2.b;
                if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                    TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                    TL_iv.RichText richText = pageblocktable.title;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                        pageblocktable.title = richText;
                    }
                    String l = s2a.l(richText);
                    SpannableStringBuilder r = s2a.r(pageblocktable.title, null, true);
                    jn0 jn0Var3 = d2aVar.a;
                    if (!jn0Var3.s) {
                        jn0Var3.s = true;
                        if (r.length() != 0 && (s2a.q(0, r.length(), r) & 1) == 0) {
                            z2 = false;
                        }
                        jn0Var3.r = z2;
                    }
                    jw9Var.setAutoBold(d2aVar.a.r);
                    if (z3 || !String.valueOf(jw9Var.getText()).equals(l)) {
                        jw9Var.setTextSilently(o24.m(r, jw9Var.getPaint().getFontMetricsInt(), false, null, 0));
                        jw9Var.f();
                    }
                }
            }
            d2aVar.updateColors();
            d2aVar.x.requestLayout();
        }
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        d2a d2aVar = new d2a(context, bqdVar);
        d2aVar.setBackground(new cx9(fqd.u0(fqd.X5, bqdVar)));
        return d2aVar;
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}
