// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class kxa extends pb6 {
    public final /* synthetic */ g1d r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kxa(g1d g1dVar, Context context) {
        super(context);
        this.r = g1dVar;
    }

    @Override // pb6, bh9
    public final void g(View view, ah9 ah9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            qg9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, qg9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                ah9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // pb6
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
