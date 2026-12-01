// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ssa extends c86 {
    public final /* synthetic */ yvc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ssa(yvc yvcVar, Context context) {
        super(context);
        this.r = yvcVar;
    }

    @Override // c86, uc9
    public final void g(View view, tc9 tc9Var) {
        va vaVar = this.r.a;
        if (vaVar != null) {
            jc9 layoutManager = vaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, jc9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                tc9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // c86
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
