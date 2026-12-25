// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class f6b extends ci6 {
    public final /* synthetic */ tcd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6b(tcd tcdVar, Context context) {
        super(context);
        this.r = tcdVar;
    }

    @Override // ci6, ro9
    public final void g(View view, qo9 qo9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            go9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, go9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                qo9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // ci6
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
