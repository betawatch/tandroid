// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class q0a extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new q0a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // kce
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        r0a r0aVar = (r0a) view;
        jn0 jn0Var = (jn0) lceVar.H;
        nz9 nz9Var = (nz9) lceVar.I;
        ArrayList arrayList = r0aVar.H;
        r0aVar.a = jn0Var;
        r0aVar.R = nz9Var;
        r0aVar.c(jn0Var);
        if (jn0Var != null) {
            jn0 jn0Var2 = r0aVar.a;
            if (jn0Var2 != null) {
                TL_iv.PageBlock pageBlock = jn0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (jn0Var.g == null) {
                jn0Var.g = new sd7();
            }
        }
        r0aVar.p();
        r0aVar.w.b();
        if (r0aVar.d0 >= arrayList.size()) {
            r0aVar.d0 = Math.max(0, arrayList.size() - 1);
        }
        r0aVar.e0 = 0.0f;
        r0aVar.b0.f(true, r0aVar.m() ? 1.0f : 0.0f);
        r0aVar.q(false);
        r0aVar.requestLayout();
        r0aVar.invalidate();
    }

    @Override // kce
    public final boolean c(lce lceVar, lce lceVar2) {
        return lceVar.d == lceVar2.d;
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        r0a r0aVar = new r0a(context, krdVar);
        r0aVar.setBackground(new by9(ord.u0(ord.X5, krdVar)));
        return r0aVar;
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        return lceVar.d == lceVar2.d;
    }

    @Override // kce
    public final boolean f() {
        return false;
    }
}
