// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class fr9 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new fr9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // rgc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        gr9 gr9Var = (gr9) view;
        vl0 vl0Var = (vl0) sgcVar.H;
        cq9 cq9Var = (cq9) sgcVar.I;
        ArrayList arrayList = gr9Var.E;
        gr9Var.a = vl0Var;
        gr9Var.O = cq9Var;
        gr9Var.c(vl0Var);
        if (vl0Var != null) {
            vl0 vl0Var2 = gr9Var.a;
            if (vl0Var2 != null) {
                TL_iv.PageBlock pageBlock = vl0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (vl0Var.g == null) {
                vl0Var.g = new i67();
            }
        }
        gr9Var.p();
        gr9Var.w.b();
        if (gr9Var.a0 >= arrayList.size()) {
            gr9Var.a0 = Math.max(0, arrayList.size() - 1);
        }
        gr9Var.b0 = 0.0f;
        gr9Var.V.e(true, gr9Var.n() ? 1.0f : 0.0f);
        gr9Var.q(false);
        gr9Var.requestLayout();
        gr9Var.invalidate();
    }

    @Override // rgc
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.d == sgcVar2.d;
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        gr9 gr9Var = new gr9(context, iwbVar);
        gr9Var.setBackground(new po9(nwb.w0(nwb.d6, iwbVar)));
        return gr9Var;
    }

    @Override // rgc
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.d == sgcVar2.d;
    }

    @Override // rgc
    public final boolean f() {
        return false;
    }
}
