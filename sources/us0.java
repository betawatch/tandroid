// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class us0 extends esa {
    public final /* synthetic */ bt0 u3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us0(bt0 bt0Var, Context context) {
        super(context, null);
        this.u3 = bt0Var;
    }

    @Override // esa, ch9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        super.dispatchDraw(canvas);
        bt0 bt0Var = this.u3;
        vd5 vd5Var = bt0Var.h;
        ys0 ys0Var = bt0Var.I;
        int i2 = 0;
        ys0Var.setVisibility(bt0Var.n.b() > 0 ? 0 : 8);
        if (vd5Var == null || !vd5Var.g()) {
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
            xd5 xd5Var = vd5Var.c;
            int c = xd5Var.c(0);
            if (c < 1) {
                i = 0;
            } else {
                i = ((((xd5Var.q(c) ? 1 : 0) + (((xd5Var.k ? 1 : 0) + xd5Var.l) + (xd5Var.j ? 1 : 0))) + c) - 1) / c;
            }
            float a = ((i * xd5Var.F) + xd5Var.a(0)) - (i > 0 ? xd5Var.D : 0.0f);
            int c2 = xd5Var.c(1);
            if (c2 >= 1) {
                i2 = ((((xd5Var.q(c2) ? 1 : 0) + (((xd5Var.k ? 1 : 0) + xd5Var.l) + (xd5Var.j ? 1 : 0))) + c2) - 1) / c2;
            }
            f = ((((((i2 * xd5Var.F) + xd5Var.a(1)) - (i2 > 0 ? xd5Var.D : 0.0f)) - a) * xd5Var.G) + a) - getPaddingTop();
        }
        ys0Var.setTranslationY(f);
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        bt0 bt0Var = this.u3;
        vd5 vd5Var = bt0Var.h;
        if (vd5Var != null && getMeasuredWidth() > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth()) {
            vd5Var.c();
        }
        bt0Var.d(View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }
}
