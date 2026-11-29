// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ii9 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new ii9());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ji9 ji9Var = (ji9) view;
        ml0 ml0Var = (ml0) ebcVar.H;
        qk9 qk9Var = (qk9) ebcVar.I;
        vi9 vi9Var = ji9Var.d;
        boolean z2 = ji9Var.f != ml0Var;
        ji9Var.f = ml0Var;
        ji9Var.h = qk9Var;
        TL_iv.PageBlock pageBlock = ml0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            ji9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = ep9.r(pageblockdetails.title, null, true);
            if (!ml0Var.s) {
                ml0Var.s = true;
                ml0Var.r = r.length() == 0 || (ep9.q(0, r.length(), r) & 1) != 0;
            }
            vi9Var.setAutoBold(ml0Var.r);
            if (z2 || !String.valueOf(vi9Var.getText()).equals(ep9.l(pageblockdetails.title))) {
                vi9Var.setTextSilently(r);
                vi9Var.f();
            }
        }
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new ji9(context, wqbVar);
    }

    @Override // dbc
    public final boolean f() {
        return false;
    }
}
