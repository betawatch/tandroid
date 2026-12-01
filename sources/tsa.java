// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class tsa extends b86 {
    public final /* synthetic */ zvc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tsa(zvc zvcVar, Context context) {
        super(context);
        this.r = zvcVar;
    }

    @Override // b86, vc9
    public final void g(View view, uc9 uc9Var) {
        va vaVar = this.r.a;
        if (vaVar != null) {
            kc9 layoutManager = vaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, kc9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                uc9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // b86
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
