// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class st0 extends j0b {
    public final /* synthetic */ yt0 u3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st0(yt0 yt0Var, Context context) {
        super(context, null);
        this.u3 = yt0Var;
    }

    @Override // j0b, pn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        super.dispatchDraw(canvas);
        yt0 yt0Var = this.u3;
        vh5 vh5Var = yt0Var.h;
        vt0 vt0Var = yt0Var.I;
        int i2 = 0;
        vt0Var.setVisibility(yt0Var.n.b() > 0 ? 0 : 8);
        if (vh5Var == null || !vh5Var.g()) {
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
            xh5 xh5Var = vh5Var.c;
            int c = xh5Var.c(0);
            if (c < 1) {
                i = 0;
            } else {
                i = ((((xh5Var.q(c) ? 1 : 0) + (((xh5Var.k ? 1 : 0) + xh5Var.l) + (xh5Var.j ? 1 : 0))) + c) - 1) / c;
            }
            float a = ((i * xh5Var.F) + xh5Var.a(0)) - (i > 0 ? xh5Var.D : 0.0f);
            int c2 = xh5Var.c(1);
            if (c2 >= 1) {
                i2 = ((((xh5Var.q(c2) ? 1 : 0) + (((xh5Var.k ? 1 : 0) + xh5Var.l) + (xh5Var.j ? 1 : 0))) + c2) - 1) / c2;
            }
            f = ((((((i2 * xh5Var.F) + xh5Var.a(1)) - (i2 > 0 ? xh5Var.D : 0.0f)) - a) * xh5Var.G) + a) - getPaddingTop();
        }
        vt0Var.setTranslationY(f);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        yt0 yt0Var = this.u3;
        vh5 vh5Var = yt0Var.h;
        if (vh5Var != null && getMeasuredWidth() > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth()) {
            vh5Var.c();
        }
        yt0Var.d(View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }
}
