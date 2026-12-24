// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.HorizontalScrollView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class nr9 extends HorizontalScrollView {
    public final ue3 a;
    public final gn b;
    public final gn c;
    public final /* synthetic */ sr9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nr9(sr9 sr9Var, Context context) {
        super(context);
        this.d = sr9Var;
        this.a = new ue3((byte) 9);
        a73 a73Var = a73.h;
        this.b = new gn(300L, this, a73Var);
        this.c = new gn(300L, this, a73Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.b.e(canScrollHorizontally(-1));
        float e2 = this.c.e(canScrollHorizontally(1));
        if (e > 0.0f || e2 > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), xw7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
        if (e > 0.0f || e2 > 0.0f) {
            canvas2.save();
            ue3 ue3Var = this.a;
            if (e > 0.0f) {
                RectF rectF = bm.P;
                rectF.set(getScrollX(), 0.0f, bm.M(48.0f) + getScrollX(), getHeight());
                ue3Var.q(canvas2, rectF, 0, e);
            }
            if (e2 > 0.0f) {
                RectF rectF2 = bm.P;
                rectF2.set((getWidth() + getScrollX()) - bm.M(48.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                ue3Var.q(canvas2, rectF2, 2, e2);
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
