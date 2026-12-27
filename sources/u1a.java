// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class u1a extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new u1a());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        TL_iv.RichText richText;
        v1a v1aVar = (v1a) view;
        jn0 jn0Var = (jn0) zaeVar.H;
        t1a t1aVar = (t1a) zaeVar.I;
        jw9 jw9Var = v1aVar.r;
        v1aVar.a = jn0Var;
        v1aVar.s = t1aVar;
        v1aVar.f(an.M(16.0f), an.M(1.0f), an.M(16.0f), an.M(8.0f));
        v1aVar.c(jn0Var);
        if (t1aVar != null) {
            richText = (TL_iv.RichText) ((by9) t1aVar).a.x3.get(Long.valueOf(jn0Var.t));
        } else {
            richText = null;
        }
        if (String.valueOf(jw9Var.getText()).equals(s2a.l(richText))) {
            return;
        }
        jw9Var.setTextSilently(o24.m(s2a.r(richText, null, true), jw9Var.getPaint().getFontMetricsInt(), false, null, 0));
        jw9Var.f();
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new v1a(context, bqdVar);
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}
