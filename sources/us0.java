// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class us0 extends lqa {
    public final /* synthetic */ bt0 u3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us0(bt0 bt0Var, Context context) {
        super(context, null);
        this.u3 = bt0Var;
    }

    @Override // lqa, kf9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        super.dispatchDraw(canvas);
        bt0 bt0Var = this.u3;
        td5 td5Var = bt0Var.h;
        ys0 ys0Var = bt0Var.I;
        int i2 = 0;
        ys0Var.setVisibility(bt0Var.n.b() > 0 ? 0 : 8);
        if (td5Var == null || !td5Var.g()) {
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
            vd5 vd5Var = td5Var.c;
            int c = vd5Var.c(0);
            if (c < 1) {
                i = 0;
            } else {
                i = ((((vd5Var.q(c) ? 1 : 0) + (((vd5Var.k ? 1 : 0) + vd5Var.l) + (vd5Var.j ? 1 : 0))) + c) - 1) / c;
            }
            float a = ((i * vd5Var.F) + vd5Var.a(0)) - (i > 0 ? vd5Var.D : 0.0f);
            int c2 = vd5Var.c(1);
            if (c2 >= 1) {
                i2 = ((((vd5Var.q(c2) ? 1 : 0) + (((vd5Var.k ? 1 : 0) + vd5Var.l) + (vd5Var.j ? 1 : 0))) + c2) - 1) / c2;
            }
            f = ((((((i2 * vd5Var.F) + vd5Var.a(1)) - (i2 > 0 ? vd5Var.D : 0.0f)) - a) * vd5Var.G) + a) - getPaddingTop();
        }
        ys0Var.setTranslationY(f);
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        bt0 bt0Var = this.u3;
        td5 td5Var = bt0Var.h;
        if (td5Var != null && getMeasuredWidth() > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth()) {
            td5Var.c();
        }
        bt0Var.d(View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }
}
