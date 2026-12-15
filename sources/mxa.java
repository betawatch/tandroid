// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mxa extends rb6 {
    public final /* synthetic */ i1d r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mxa(i1d i1dVar, Context context) {
        super(context);
        this.r = i1dVar;
    }

    @Override // rb6, dh9
    public final void g(View view, ch9 ch9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            sg9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, sg9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                ch9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // rb6
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
