// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class gs9 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new gs9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // hic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        hs9 hs9Var = (hs9) view;
        wl0 wl0Var = (wl0) iicVar.H;
        dr9 dr9Var = (dr9) iicVar.I;
        ArrayList arrayList = hs9Var.E;
        hs9Var.a = wl0Var;
        hs9Var.O = dr9Var;
        hs9Var.c(wl0Var);
        if (wl0Var != null) {
            wl0 wl0Var2 = hs9Var.a;
            if (wl0Var2 != null) {
                TL_iv.PageBlock pageBlock = wl0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (wl0Var.g == null) {
                wl0Var.g = new v67();
            }
        }
        hs9Var.p();
        hs9Var.w.b();
        if (hs9Var.a0 >= arrayList.size()) {
            hs9Var.a0 = Math.max(0, arrayList.size() - 1);
        }
        hs9Var.b0 = 0.0f;
        hs9Var.V.e(true, hs9Var.n() ? 1.0f : 0.0f);
        hs9Var.q(false);
        hs9Var.requestLayout();
        hs9Var.invalidate();
    }

    @Override // hic
    public final boolean c(iic iicVar, iic iicVar2) {
        return iicVar.d == iicVar2.d;
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        hs9 hs9Var = new hs9(context, aybVar);
        hs9Var.setBackground(new rp9(eyb.u0(eyb.X5, aybVar)));
        return hs9Var;
    }

    @Override // hic
    public final boolean e(iic iicVar, iic iicVar2) {
        return iicVar.d == iicVar2.d;
    }

    @Override // hic
    public final boolean f() {
        return false;
    }
}
