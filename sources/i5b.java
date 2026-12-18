// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class i5b extends vg6 {
    public final /* synthetic */ rbd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5b(rbd rbdVar, Context context) {
        super(context);
        this.r = rbdVar;
    }

    @Override // vg6, yn9
    public final void g(View view, xn9 xn9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            nn9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, nn9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                xn9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // vg6
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
