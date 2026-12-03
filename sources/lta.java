// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lta extends v86 {
    public final /* synthetic */ twc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lta(twc twcVar, Context context) {
        super(context);
        this.r = twcVar;
    }

    @Override // v86, kd9
    public final void g(View view, jd9 jd9Var) {
        wa waVar = this.r.a;
        if (waVar != null) {
            zc9 layoutManager = waVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, zc9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                jd9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // v86
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
