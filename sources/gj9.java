// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class gj9 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new gj9());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        hj9 hj9Var = (hj9) view;
        mk0 mk0Var = (mk0) accVar.H;
        nl9 nl9Var = (nl9) accVar.I;
        tj9 tj9Var = hj9Var.d;
        boolean z2 = hj9Var.f != mk0Var;
        hj9Var.f = mk0Var;
        hj9Var.h = nl9Var;
        TL_iv.PageBlock pageBlock = mk0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            hj9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = cq9.r(pageblockdetails.title, null, true);
            if (!mk0Var.s) {
                mk0Var.s = true;
                mk0Var.r = r.length() == 0 || (cq9.q(0, r.length(), r) & 1) != 0;
            }
            tj9Var.setAutoBold(mk0Var.r);
            if (z2 || !String.valueOf(tj9Var.getText()).equals(cq9.l(pageblockdetails.title))) {
                tj9Var.setTextSilently(r);
                tj9Var.f();
            }
        }
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new hj9(context, trbVar);
    }

    @Override // zbc
    public final boolean f() {
        return false;
    }
}
