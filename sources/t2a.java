// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class t2a extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new t2a());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        TL_iv.RichText richText;
        u2a u2aVar = (u2a) view;
        jn0 jn0Var = (jn0) lceVar.H;
        s2a s2aVar = (s2a) lceVar.I;
        ix9 ix9Var = u2aVar.r;
        u2aVar.a = jn0Var;
        u2aVar.s = s2aVar;
        u2aVar.f(an.M(16.0f), an.M(1.0f), an.M(16.0f), an.M(8.0f));
        u2aVar.c(jn0Var);
        if (s2aVar != null) {
            richText = (TL_iv.RichText) ((bz9) s2aVar).a.x3.get(Long.valueOf(jn0Var.t));
        } else {
            richText = null;
        }
        if (String.valueOf(ix9Var.getText()).equals(r3a.l(richText))) {
            return;
        }
        ix9Var.setTextSilently(p24.m(r3a.r(richText, null, true), ix9Var.getPaint().getFontMetricsInt(), false, null, 0));
        ix9Var.f();
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new u2a(context, krdVar);
    }

    @Override // kce
    public final boolean f() {
        return false;
    }
}
