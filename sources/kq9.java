// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class kq9 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new kq9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // xfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        lq9 lq9Var = (lq9) view;
        ql0 ql0Var = (ql0) yfcVar.H;
        hp9 hp9Var = (hp9) yfcVar.I;
        ArrayList arrayList = lq9Var.E;
        lq9Var.a = ql0Var;
        lq9Var.O = hp9Var;
        lq9Var.c(ql0Var);
        if (ql0Var != null) {
            ql0 ql0Var2 = lq9Var.a;
            if (ql0Var2 != null) {
                TL_iv.PageBlock pageBlock = ql0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (ql0Var.g == null) {
                ql0Var.g = new e57();
            }
        }
        lq9Var.p();
        lq9Var.w.b();
        if (lq9Var.a0 >= arrayList.size()) {
            lq9Var.a0 = Math.max(0, arrayList.size() - 1);
        }
        lq9Var.b0 = 0.0f;
        lq9Var.V.e(true, lq9Var.n() ? 1.0f : 0.0f);
        lq9Var.q(false);
        lq9Var.requestLayout();
        lq9Var.invalidate();
    }

    @Override // xfc
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.d == yfcVar2.d;
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        lq9 lq9Var = new lq9(context, nvbVar);
        lq9Var.setBackground(new vn9(svb.w0(svb.d6, nvbVar)));
        return lq9Var;
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.d == yfcVar2.d;
    }

    @Override // xfc
    public final boolean f() {
        return false;
    }
}
