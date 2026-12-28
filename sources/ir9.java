// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ir9 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new ir9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // c3f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        jr9 jr9Var = (jr9) view;
        nm0 nm0Var = (nm0) d3fVar.H;
        fq9 fq9Var = (fq9) d3fVar.I;
        ArrayList arrayList = jr9Var.H;
        jr9Var.a = nm0Var;
        jr9Var.R = fq9Var;
        jr9Var.c(nm0Var);
        if (nm0Var != null) {
            nm0 nm0Var2 = jr9Var.a;
            if (nm0Var2 != null) {
                TL_iv.PageBlock pageBlock = nm0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (nm0Var.g == null) {
                nm0Var.g = new v67();
            }
        }
        jr9Var.p();
        jr9Var.w.b();
        if (jr9Var.d0 >= arrayList.size()) {
            jr9Var.d0 = Math.max(0, arrayList.size() - 1);
        }
        jr9Var.e0 = 0.0f;
        jr9Var.b0.f(true, jr9Var.m() ? 1.0f : 0.0f);
        jr9Var.q(false);
        jr9Var.requestLayout();
        jr9Var.invalidate();
    }

    @Override // c3f
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.d == d3fVar2.d;
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        jr9 jr9Var = new jr9(context, wieVar);
        jr9Var.setBackground(new uo9(aje.u0(aje.X5, wieVar)));
        return jr9Var;
    }

    @Override // c3f
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.d == d3fVar2.d;
    }

    @Override // c3f
    public final boolean f() {
        return false;
    }
}
