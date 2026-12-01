// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class eo9 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new eo9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // gdc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        fo9 fo9Var = (fo9) view;
        xk0 xk0Var = (xk0) hdcVar.H;
        bn9 bn9Var = (bn9) hdcVar.I;
        ArrayList arrayList = fo9Var.E;
        fo9Var.a = xk0Var;
        fo9Var.O = bn9Var;
        fo9Var.c(xk0Var);
        if (xk0Var != null) {
            xk0 xk0Var2 = fo9Var.a;
            if (xk0Var2 != null) {
                TL_iv.PageBlock pageBlock = xk0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (xk0Var.g == null) {
                xk0Var.g = new t37();
            }
        }
        fo9Var.p();
        fo9Var.w.b();
        if (fo9Var.a0 >= arrayList.size()) {
            fo9Var.a0 = Math.max(0, arrayList.size() - 1);
        }
        fo9Var.b0 = 0.0f;
        fo9Var.V.e(true, fo9Var.n() ? 1.0f : 0.0f);
        fo9Var.q(false);
        fo9Var.requestLayout();
        fo9Var.invalidate();
    }

    @Override // gdc
    public final boolean c(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.d == hdcVar2.d;
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        fo9 fo9Var = new fo9(context, atbVar);
        fo9Var.setBackground(new ol9(etb.v0(etb.d6, atbVar)));
        return fo9Var;
    }

    @Override // gdc
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.d == hdcVar2.d;
    }

    @Override // gdc
    public final boolean f() {
        return false;
    }
}
