// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class bt9 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new bt9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // u6f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ct9 ct9Var = (ct9) view;
        nm0 nm0Var = (nm0) v6fVar.H;
        yr9 yr9Var = (yr9) v6fVar.I;
        ArrayList arrayList = ct9Var.H;
        ct9Var.a = nm0Var;
        ct9Var.R = yr9Var;
        ct9Var.c(nm0Var);
        if (nm0Var != null) {
            nm0 nm0Var2 = ct9Var.a;
            if (nm0Var2 != null) {
                TL_iv.PageBlock pageBlock = nm0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (nm0Var.g == null) {
                nm0Var.g = new c87();
            }
        }
        ct9Var.p();
        ct9Var.w.b();
        if (ct9Var.d0 >= arrayList.size()) {
            ct9Var.d0 = Math.max(0, arrayList.size() - 1);
        }
        ct9Var.e0 = 0.0f;
        ct9Var.b0.f(true, ct9Var.m() ? 1.0f : 0.0f);
        ct9Var.q(false);
        ct9Var.requestLayout();
        ct9Var.invalidate();
    }

    @Override // u6f
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.d == v6fVar2.d;
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        ct9 ct9Var = new ct9(context, uleVar);
        ct9Var.setBackground(new nq9(yle.u0(yle.X5, uleVar)));
        return ct9Var;
    }

    @Override // u6f
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.d == v6fVar2.d;
    }

    @Override // u6f
    public final boolean f() {
        return false;
    }
}
