// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class fs9 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new fs9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // fic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        gs9 gs9Var = (gs9) view;
        wl0 wl0Var = (wl0) gicVar.H;
        cr9 cr9Var = (cr9) gicVar.I;
        ArrayList arrayList = gs9Var.E;
        gs9Var.a = wl0Var;
        gs9Var.O = cr9Var;
        gs9Var.c(wl0Var);
        if (wl0Var != null) {
            wl0 wl0Var2 = gs9Var.a;
            if (wl0Var2 != null) {
                TL_iv.PageBlock pageBlock = wl0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (wl0Var.g == null) {
                wl0Var.g = new u67();
            }
        }
        gs9Var.p();
        gs9Var.w.b();
        if (gs9Var.a0 >= arrayList.size()) {
            gs9Var.a0 = Math.max(0, arrayList.size() - 1);
        }
        gs9Var.b0 = 0.0f;
        gs9Var.V.e(true, gs9Var.n() ? 1.0f : 0.0f);
        gs9Var.q(false);
        gs9Var.requestLayout();
        gs9Var.invalidate();
    }

    @Override // fic
    public final boolean c(gic gicVar, gic gicVar2) {
        return gicVar.d == gicVar2.d;
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        gs9 gs9Var = new gs9(context, yxbVar);
        gs9Var.setBackground(new qp9(cyb.u0(cyb.X5, yxbVar)));
        return gs9Var;
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        return gicVar.d == gicVar2.d;
    }

    @Override // fic
    public final boolean f() {
        return false;
    }
}
