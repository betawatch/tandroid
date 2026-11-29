// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pqa extends w66 {
    public final /* synthetic */ utc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pqa(utc utcVar, Context context) {
        super(context);
        this.r = utcVar;
    }

    @Override // w66, ta9
    public final void g(View view, sa9 sa9Var) {
        wa waVar = this.r.a;
        if (waVar != null) {
            ia9 layoutManager = waVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, ia9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                sa9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // w66
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
