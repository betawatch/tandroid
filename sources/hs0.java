// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hs0 extends qga {
    public final /* synthetic */ ns0 u3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs0(ns0 ns0Var, Context context) {
        super(context, null);
        this.u3 = ns0Var;
    }

    @Override // qga, a89, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        super.dispatchDraw(canvas);
        ns0 ns0Var = this.u3;
        f95 f95Var = ns0Var.h;
        ls0 ls0Var = ns0Var.I;
        int i2 = 0;
        ls0Var.setVisibility(ns0Var.n.b() > 0 ? 0 : 8);
        if (f95Var == null || !f95Var.g()) {
            int i3 = 0;
            while (i2 < getChildCount()) {
                int bottom = getChildAt(i2).getBottom() - getPaddingTop();
                if (bottom > i3) {
                    i3 = bottom;
                }
                i2++;
            }
            f = i3;
        } else {
            h95 h95Var = f95Var.c;
            int c = h95Var.c(0);
            if (c < 1) {
                i = 0;
            } else {
                i = ((((h95Var.q(c) ? 1 : 0) + (((h95Var.k ? 1 : 0) + h95Var.l) + (h95Var.j ? 1 : 0))) + c) - 1) / c;
            }
            float a = ((i * h95Var.F) + h95Var.a(0)) - (i > 0 ? h95Var.D : 0.0f);
            int c2 = h95Var.c(1);
            if (c2 >= 1) {
                i2 = ((((h95Var.q(c2) ? 1 : 0) + (((h95Var.k ? 1 : 0) + h95Var.l) + (h95Var.j ? 1 : 0))) + c2) - 1) / c2;
            }
            f = ((((((i2 * h95Var.F) + h95Var.a(1)) - (i2 > 0 ? h95Var.D : 0.0f)) - a) * h95Var.G) + a) - getPaddingTop();
        }
        ls0Var.setTranslationY(f);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        ns0 ns0Var = this.u3;
        f95 f95Var = ns0Var.h;
        if (f95Var != null && getMeasuredWidth() > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth()) {
            f95Var.c();
        }
        ns0Var.d(View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }
}
