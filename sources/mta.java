// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class mta extends x86 {
    public final /* synthetic */ uwc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mta(uwc uwcVar, Context context) {
        super(context);
        this.r = uwcVar;
    }

    @Override // x86, ld9
    public final void g(View view, kd9 kd9Var) {
        wa waVar = this.r.a;
        if (waVar != null) {
            ad9 layoutManager = waVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, ad9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                kd9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // x86
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
