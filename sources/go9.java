// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class go9 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new go9());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        TL_iv.RichText richText;
        ho9 ho9Var = (ho9) view;
        ml0 ml0Var = (ml0) ebcVar.H;
        fo9 fo9Var = (fo9) ebcVar.I;
        vi9 vi9Var = ho9Var.r;
        ho9Var.a = ml0Var;
        ho9Var.s = fo9Var;
        ho9Var.f(hm.L(16.0f), hm.L(1.0f), hm.L(16.0f), hm.L(8.0f));
        ho9Var.c(ml0Var);
        if (fo9Var != null) {
            richText = (TL_iv.RichText) ((ok9) fo9Var).a.u3.get(Long.valueOf(ml0Var.t));
        } else {
            richText = null;
        }
        if (String.valueOf(vi9Var.getText()).equals(ep9.l(richText))) {
            return;
        }
        vi9Var.setTextSilently(uw3.m(ep9.r(richText, null, true), vi9Var.getPaint().getFontMetricsInt(), false, null, 0));
        vi9Var.f();
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new ho9(context, wqbVar);
    }

    @Override // dbc
    public final boolean f() {
        return false;
    }
}
