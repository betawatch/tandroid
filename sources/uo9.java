// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class uo9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new uo9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // bec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        vo9 vo9Var = (vo9) view;
        jl0 jl0Var = (jl0) cecVar.H;
        rn9 rn9Var = (rn9) cecVar.I;
        ArrayList arrayList = vo9Var.E;
        vo9Var.a = jl0Var;
        vo9Var.O = rn9Var;
        vo9Var.c(jl0Var);
        if (jl0Var != null) {
            jl0 jl0Var2 = vo9Var.a;
            if (jl0Var2 != null) {
                TL_iv.PageBlock pageBlock = jl0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (jl0Var.g == null) {
                jl0Var.g = new n47();
            }
        }
        vo9Var.p();
        vo9Var.w.b();
        if (vo9Var.a0 >= arrayList.size()) {
            vo9Var.a0 = Math.max(0, arrayList.size() - 1);
        }
        vo9Var.b0 = 0.0f;
        vo9Var.V.e(true, vo9Var.n() ? 1.0f : 0.0f);
        vo9Var.q(false);
        vo9Var.requestLayout();
        vo9Var.invalidate();
    }

    @Override // bec
    public final boolean c(cec cecVar, cec cecVar2) {
        return cecVar.d == cecVar2.d;
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        vo9 vo9Var = new vo9(context, stbVar);
        vo9Var.setBackground(new em9(xtb.v0(xtb.d6, stbVar)));
        return vo9Var;
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.d == cecVar2.d;
    }

    @Override // bec
    public final boolean f() {
        return false;
    }
}
