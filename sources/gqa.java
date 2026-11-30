// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gqa extends b66 {
    public final /* synthetic */ ktc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gqa(ktc ktcVar, Context context) {
        super(context);
        this.r = ktcVar;
    }

    @Override // b66, ja9
    public final void g(View view, ia9 ia9Var) {
        va vaVar = this.r.a;
        if (vaVar != null) {
            y99 layoutManager = vaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, y99.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                ia9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // b66
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
