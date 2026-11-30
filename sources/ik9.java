// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.HorizontalScrollView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ik9 extends HorizontalScrollView {
    public final cn3 a;
    public final mm b;
    public final mm c;
    public final /* synthetic */ nk9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik9(nk9 nk9Var, Context context) {
        super(context);
        this.d = nk9Var;
        this.a = new cn3((byte) 8);
        v43 v43Var = v43.h;
        this.b = new mm(300L, this, v43Var);
        this.c = new mm(300L, this, v43Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.b.d(canScrollHorizontally(-1));
        float d2 = this.c.d(canScrollHorizontally(1));
        if (d > 0.0f || d2 > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), lq7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
        if (d > 0.0f || d2 > 0.0f) {
            canvas2.save();
            cn3 cn3Var = this.a;
            if (d > 0.0f) {
                RectF rectF = hl.P;
                rectF.set(getScrollX(), 0.0f, hl.M(48.0f) + getScrollX(), getHeight());
                cn3Var.r(canvas2, rectF, 0, d);
            }
            if (d2 > 0.0f) {
                RectF rectF2 = hl.P;
                rectF2.set((getWidth() + getScrollX()) - hl.M(48.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                cn3Var.r(canvas2, rectF2, 2, d2);
            }
            canvas2.restore();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode == 1073741824) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0), i2);
        int measuredWidth = getMeasuredWidth();
        int i3 = this.d.l0;
        if (mode == Integer.MIN_VALUE) {
            i3 = Math.min(i3, View.MeasureSpec.getSize(i));
        }
        setMeasuredDimension(Math.min(measuredWidth, i3), getMeasuredHeight());
    }
}
