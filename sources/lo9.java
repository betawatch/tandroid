// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class lo9 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new lo9());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        mo9 mo9Var = (mo9) view;
        wl0 wl0Var = (wl0) iicVar.H;
        tq9 tq9Var = (tq9) iicVar.I;
        zo9 zo9Var = mo9Var.d;
        boolean z2 = mo9Var.f != wl0Var;
        mo9Var.f = wl0Var;
        mo9Var.h = tq9Var;
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            mo9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = iv9.r(pageblockdetails.title, null, true);
            if (!wl0Var.s) {
                wl0Var.s = true;
                wl0Var.r = r.length() == 0 || (iv9.q(0, r.length(), r) & 1) != 0;
            }
            zo9Var.setAutoBold(wl0Var.r);
            if (z2 || !String.valueOf(zo9Var.getText()).equals(iv9.l(pageblockdetails.title))) {
                zo9Var.setTextSilently(r);
                zo9Var.f();
            }
        }
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new mo9(context, aybVar);
    }

    @Override // hic
    public final boolean f() {
        return false;
    }
}
