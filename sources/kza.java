// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class kza extends dc6 {
    public final /* synthetic */ o4d r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kza(o4d o4dVar, Context context) {
        super(context);
        this.r = o4dVar;
    }

    @Override // dc6, yi9
    public final void g(View view, xi9 xi9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            ni9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, ni9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                xi9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // dc6
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
