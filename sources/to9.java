// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class to9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new to9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // bec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        uo9 uo9Var = (uo9) view;
        kl0 kl0Var = (kl0) cecVar.H;
        qn9 qn9Var = (qn9) cecVar.I;
        ArrayList arrayList = uo9Var.E;
        uo9Var.a = kl0Var;
        uo9Var.O = qn9Var;
        uo9Var.c(kl0Var);
        if (kl0Var != null) {
            kl0 kl0Var2 = uo9Var.a;
            if (kl0Var2 != null) {
                TL_iv.PageBlock pageBlock = kl0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (kl0Var.g == null) {
                kl0Var.g = new o47();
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

    @Override // bec
    public final boolean c(cec cecVar, cec cecVar2) {
        return cecVar.d == cecVar2.d;
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        uo9 uo9Var = new uo9(context, stbVar);
        uo9Var.setBackground(new em9(wtb.v0(wtb.d6, stbVar)));
        return uo9Var;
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
