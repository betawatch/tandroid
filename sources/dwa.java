// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class dwa extends sa6 {
    public final /* synthetic */ kzc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dwa(kzc kzcVar, Context context) {
        super(context);
        this.r = kzcVar;
    }

    @Override // sa6, eg9
    public final void g(View view, dg9 dg9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            tf9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, tf9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                dg9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // sa6
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
