// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ks0 extends lla {
    public final /* synthetic */ qs0 u3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks0(qs0 qs0Var, Context context) {
        super(context, null);
        this.u3 = qs0Var;
    }

    @Override // lla, rb9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        super.dispatchDraw(canvas);
        qs0 qs0Var = this.u3;
        bb5 bb5Var = qs0Var.h;
        os0 os0Var = qs0Var.I;
        int i2 = 0;
        os0Var.setVisibility(qs0Var.n.b() > 0 ? 0 : 8);
        if (bb5Var == null || !bb5Var.g()) {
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
            db5 db5Var = bb5Var.c;
            int c = db5Var.c(0);
            if (c < 1) {
                i = 0;
            } else {
                i = ((((db5Var.q(c) ? 1 : 0) + (((db5Var.k ? 1 : 0) + db5Var.l) + (db5Var.j ? 1 : 0))) + c) - 1) / c;
            }
            float a = ((i * db5Var.F) + db5Var.a(0)) - (i > 0 ? db5Var.D : 0.0f);
            int c2 = db5Var.c(1);
            if (c2 >= 1) {
                i2 = ((((db5Var.q(c2) ? 1 : 0) + (((db5Var.k ? 1 : 0) + db5Var.l) + (db5Var.j ? 1 : 0))) + c2) - 1) / c2;
            }
            f = ((((((i2 * db5Var.F) + db5Var.a(1)) - (i2 > 0 ? db5Var.D : 0.0f)) - a) * db5Var.G) + a) - getPaddingTop();
        }
        os0Var.setTranslationY(f);
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        qs0 qs0Var = this.u3;
        bb5 bb5Var = qs0Var.h;
        if (bb5Var != null && getMeasuredWidth() > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth()) {
            bb5Var.c();
        }
        qs0Var.d(View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }
}
