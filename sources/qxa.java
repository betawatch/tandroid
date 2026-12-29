// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class qxa extends yb6 {
    public final /* synthetic */ rrf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qxa(rrf rrfVar, Context context) {
        super(context);
        this.r = rrfVar;
    }

    @Override // yb6, yh9
    public final void g(View view, xh9 xh9Var) {
        xa xaVar = this.r.a;
        if (xaVar != null) {
            nh9 layoutManager = xaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, nh9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                xh9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // yb6
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
