// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class gxa extends mb6 {
    public final /* synthetic */ v0d r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gxa(v0d v0dVar, Context context) {
        super(context);
        this.r = v0dVar;
    }

    @Override // mb6, xg9
    public final void g(View view, wg9 wg9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            mg9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, mg9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                wg9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // mb6
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
