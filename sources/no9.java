// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class no9 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new no9());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        oo9 oo9Var = (oo9) view;
        wl0 wl0Var = (wl0) kicVar.H;
        vq9 vq9Var = (vq9) kicVar.I;
        bp9 bp9Var = oo9Var.d;
        boolean z2 = oo9Var.f != wl0Var;
        oo9Var.f = wl0Var;
        oo9Var.h = vq9Var;
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            oo9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = lv9.r(pageblockdetails.title, null, true);
            if (!wl0Var.s) {
                wl0Var.s = true;
                wl0Var.r = r.length() == 0 || (lv9.q(0, r.length(), r) & 1) != 0;
            }
            bp9Var.setAutoBold(wl0Var.r);
            if (z2 || !String.valueOf(bp9Var.getText()).equals(lv9.l(pageblockdetails.title))) {
                bp9Var.setTextSilently(r);
                bp9Var.f();
            }
        }
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new oo9(context, cybVar);
    }

    @Override // jic
    public final boolean f() {
        return false;
    }
}
