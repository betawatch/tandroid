// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class do9 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new do9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // edc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        eo9 eo9Var = (eo9) view;
        xk0 xk0Var = (xk0) fdcVar.H;
        an9 an9Var = (an9) fdcVar.I;
        ArrayList arrayList = eo9Var.E;
        eo9Var.a = xk0Var;
        eo9Var.O = an9Var;
        eo9Var.c(xk0Var);
        if (xk0Var != null) {
            xk0 xk0Var2 = eo9Var.a;
            if (xk0Var2 != null) {
                TL_iv.PageBlock pageBlock = xk0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (xk0Var.g == null) {
                xk0Var.g = new u37();
            }
        }
        eo9Var.p();
        eo9Var.w.b();
        if (eo9Var.a0 >= arrayList.size()) {
            eo9Var.a0 = Math.max(0, arrayList.size() - 1);
        }
        eo9Var.b0 = 0.0f;
        eo9Var.V.e(true, eo9Var.n() ? 1.0f : 0.0f);
        eo9Var.q(false);
        eo9Var.requestLayout();
        eo9Var.invalidate();
    }

    @Override // edc
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.d == fdcVar2.d;
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        eo9 eo9Var = new eo9(context, ysbVar);
        eo9Var.setBackground(new nl9(ctb.v0(ctb.d6, ysbVar)));
        return eo9Var;
    }

    @Override // edc
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.d == fdcVar2.d;
    }

    @Override // edc
    public final boolean f() {
        return false;
    }
}
