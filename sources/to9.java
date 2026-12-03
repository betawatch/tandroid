// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class to9 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new to9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // aec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        uo9 uo9Var = (uo9) view;
        jl0 jl0Var = (jl0) becVar.H;
        qn9 qn9Var = (qn9) becVar.I;
        ArrayList arrayList = uo9Var.E;
        uo9Var.a = jl0Var;
        uo9Var.O = qn9Var;
        uo9Var.c(jl0Var);
        if (jl0Var != null) {
            jl0 jl0Var2 = uo9Var.a;
            if (jl0Var2 != null) {
                TL_iv.PageBlock pageBlock = jl0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (jl0Var.g == null) {
                jl0Var.g = new m47();
            }
        }
        uo9Var.p();
        uo9Var.w.b();
        if (uo9Var.a0 >= arrayList.size()) {
            uo9Var.a0 = Math.max(0, arrayList.size() - 1);
        }
        uo9Var.b0 = 0.0f;
        uo9Var.V.e(true, uo9Var.n() ? 1.0f : 0.0f);
        uo9Var.q(false);
        uo9Var.requestLayout();
        uo9Var.invalidate();
    }

    @Override // aec
    public final boolean c(bec becVar, bec becVar2) {
        return becVar.d == becVar2.d;
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        uo9 uo9Var = new uo9(context, rtbVar);
        uo9Var.setBackground(new dm9(wtb.v0(wtb.d6, rtbVar)));
        return uo9Var;
    }

    @Override // aec
    public final boolean e(bec becVar, bec becVar2) {
        return becVar.d == becVar2.d;
    }

    @Override // aec
    public final boolean f() {
        return false;
    }
}
