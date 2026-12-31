// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class uj9 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new uj9());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        vj9 vj9Var = (vj9) view;
        hm0 hm0Var = (hm0) affVar.H;
        xl9 xl9Var = (xl9) affVar.I;
        gk9 gk9Var = vj9Var.d;
        boolean z2 = vj9Var.f != hm0Var;
        vj9Var.f = hm0Var;
        vj9Var.h = xl9Var;
        wjc wjcVar = hm0Var.b;
        if (wjcVar instanceof mkc) {
            mkc mkcVar = (mkc) wjcVar;
            vj9Var.c.a(mkcVar.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = eq9.r(mkcVar.title, null, true);
            if (!hm0Var.s) {
                hm0Var.s = true;
                hm0Var.r = r.length() == 0 || (eq9.q(0, r.length(), r) & 1) != 0;
            }
            gk9Var.setAutoBold(hm0Var.r);
            if (z2 || !String.valueOf(gk9Var.getText()).equals(eq9.l(mkcVar.title))) {
                gk9Var.setTextSilently(r);
                gk9Var.f();
            }
        }
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new vj9(context, wueVar);
    }

    @Override // zef
    public final boolean f() {
        return false;
    }
}
