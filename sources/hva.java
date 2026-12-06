// default package

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class hva extends m96 {
    public final /* synthetic */ syc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hva(syc sycVar, Context context) {
        super(context);
        this.r = sycVar;
    }

    @Override // m96, af9
    public final void g(View view, ze9 ze9Var) {
        ya yaVar = this.r.a;
        if (yaVar != null) {
            pe9 layoutManager = yaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, pe9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                ze9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override // m96
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
