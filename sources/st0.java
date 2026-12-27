// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class st0 extends i1b {
    public final /* synthetic */ yt0 u3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st0(yt0 yt0Var, Context context) {
        super(context, null);
        this.u3 = yt0Var;
    }

    @Override // i1b, oo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        super.dispatchDraw(canvas);
        yt0 yt0Var = this.u3;
        xh5 xh5Var = yt0Var.h;
        vt0 vt0Var = yt0Var.I;
        int i2 = 0;
        vt0Var.setVisibility(yt0Var.n.b() > 0 ? 0 : 8);
        if (xh5Var == null || !xh5Var.g()) {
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
            zh5 zh5Var = xh5Var.c;
            int c = zh5Var.c(0);
            if (c < 1) {
                i = 0;
            } else {
                i = ((((zh5Var.q(c) ? 1 : 0) + (((zh5Var.k ? 1 : 0) + zh5Var.l) + (zh5Var.j ? 1 : 0))) + c) - 1) / c;
            }
            float a = ((i * zh5Var.F) + zh5Var.a(0)) - (i > 0 ? zh5Var.D : 0.0f);
            int c2 = zh5Var.c(1);
            if (c2 >= 1) {
                i2 = ((((zh5Var.q(c2) ? 1 : 0) + (((zh5Var.k ? 1 : 0) + zh5Var.l) + (zh5Var.j ? 1 : 0))) + c2) - 1) / c2;
            }
            f = ((((((i2 * zh5Var.F) + zh5Var.a(1)) - (i2 > 0 ? zh5Var.D : 0.0f)) - a) * zh5Var.G) + a) - getPaddingTop();
        }
        vt0Var.setTranslationY(f);
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        yt0 yt0Var = this.u3;
        xh5 xh5Var = yt0Var.h;
        if (xh5Var != null && getMeasuredWidth() > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth()) {
            xh5Var.c();
        }
        yt0Var.d(View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }
}
