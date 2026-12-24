// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class cx9 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new cx9());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        dx9 dx9Var = (dx9) view;
        nn0 nn0Var = (nn0) htcVar.H;
        kz9 kz9Var = (kz9) htcVar.I;
        px9 px9Var = dx9Var.d;
        boolean z2 = dx9Var.f != nn0Var;
        dx9Var.f = nn0Var;
        dx9Var.h = kz9Var;
        TL_iv.PageBlock pageBlock = nn0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            dx9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = y3a.r(pageblockdetails.title, null, true);
            if (!nn0Var.s) {
                nn0Var.s = true;
                nn0Var.r = r.length() == 0 || (y3a.q(0, r.length(), r) & 1) != 0;
            }
            px9Var.setAutoBold(nn0Var.r);
            if (z2 || !String.valueOf(px9Var.getText()).equals(y3a.l(pageblockdetails.title))) {
                px9Var.setTextSilently(r);
                px9Var.f();
            }
        }
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new dx9(context, h8cVar);
    }

    @Override // gtc
    public final boolean f() {
        return false;
    }
}
