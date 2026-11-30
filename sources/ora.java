// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ora extends f76 {
    public final /* synthetic */ vuc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ora(vuc vucVar, Context context) {
        super(context);
        this.r = vucVar;
    }

    @Override // f76, qb9
    public final void g(View view, pb9 pb9Var) {
        wa waVar = this.r.a;
        if (waVar != null) {
            fb9 layoutManager = waVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, fb9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                pb9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // f76
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
