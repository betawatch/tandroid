// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class fs0 extends aua {
    public final /* synthetic */ ls0 r3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs0(ls0 ls0Var, Context context) {
        super(context, null);
        this.r3 = ls0Var;
    }

    @Override // aua, bi9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        super.dispatchDraw(canvas);
        ls0 ls0Var = this.r3;
        pc5 pc5Var = ls0Var.h;
        is0 is0Var = ls0Var.F;
        int i2 = 0;
        is0Var.setVisibility(ls0Var.n.b() > 0 ? 0 : 8);
        if (pc5Var == null || !pc5Var.g()) {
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
            rc5 rc5Var = pc5Var.c;
            int c = rc5Var.c(0);
            if (c < 1) {
                i = 0;
            } else {
                i = ((((rc5Var.q(c) ? 1 : 0) + (((rc5Var.k ? 1 : 0) + rc5Var.l) + (rc5Var.j ? 1 : 0))) + c) - 1) / c;
            }
            float a = ((i * rc5Var.F) + rc5Var.a(0)) - (i > 0 ? rc5Var.D : 0.0f);
            int c2 = rc5Var.c(1);
            if (c2 >= 1) {
                i2 = ((((rc5Var.q(c2) ? 1 : 0) + (((rc5Var.k ? 1 : 0) + rc5Var.l) + (rc5Var.j ? 1 : 0))) + c2) - 1) / c2;
            }
            f = ((((((i2 * rc5Var.F) + rc5Var.a(1)) - (i2 > 0 ? rc5Var.D : 0.0f)) - a) * rc5Var.G) + a) - getPaddingTop();
        }
        is0Var.setTranslationY(f);
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        ls0 ls0Var = this.r3;
        pc5 pc5Var = ls0Var.h;
        if (pc5Var != null && getMeasuredWidth() > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth()) {
            pc5Var.c();
        }
        ls0Var.d(View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }
}
