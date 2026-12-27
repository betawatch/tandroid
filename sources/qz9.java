// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class qz9 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new qz9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // yae
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        rz9 rz9Var = (rz9) view;
        jn0 jn0Var = (jn0) zaeVar.H;
        ny9 ny9Var = (ny9) zaeVar.I;
        ArrayList arrayList = rz9Var.H;
        rz9Var.a = jn0Var;
        rz9Var.R = ny9Var;
        rz9Var.c(jn0Var);
        if (jn0Var != null) {
            jn0 jn0Var2 = rz9Var.a;
            if (jn0Var2 != null) {
                TL_iv.PageBlock pageBlock = jn0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (jn0Var.g == null) {
                jn0Var.g = new ed7();
            }
        }
        rz9Var.p();
        rz9Var.w.b();
        if (rz9Var.d0 >= arrayList.size()) {
            rz9Var.d0 = Math.max(0, arrayList.size() - 1);
        }
        rz9Var.e0 = 0.0f;
        rz9Var.b0.f(true, rz9Var.m() ? 1.0f : 0.0f);
        rz9Var.q(false);
        rz9Var.requestLayout();
        rz9Var.invalidate();
    }

    @Override // yae
    public final boolean c(zae zaeVar, zae zaeVar2) {
        return zaeVar.d == zaeVar2.d;
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        rz9 rz9Var = new rz9(context, bqdVar);
        rz9Var.setBackground(new cx9(fqd.u0(fqd.X5, bqdVar)));
        return rz9Var;
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return zaeVar.d == zaeVar2.d;
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}
