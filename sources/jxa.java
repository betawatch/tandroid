// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class jxa extends ob6 {
    public final /* synthetic */ e1d r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jxa(e1d e1dVar, Context context) {
        super(context);
        this.r = e1dVar;
    }

    @Override // ob6, ah9
    public final void g(View view, zg9 zg9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            pg9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, pg9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                zg9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // ob6
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
