// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class cma extends i66 {
    public final /* synthetic */ nzf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cma(nzf nzfVar, Context context) {
        super(context);
        this.r = nzfVar;
    }

    @Override // i66, v89
    public final void g(View view, u89 u89Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            k89 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, k89.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                u89Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // i66
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
