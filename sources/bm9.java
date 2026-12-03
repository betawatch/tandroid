// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.HorizontalScrollView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class bm9 extends HorizontalScrollView {
    public final no3 a;
    public final tm b;
    public final tm c;
    public final /* synthetic */ gm9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm9(gm9 gm9Var, Context context) {
        super(context);
        this.d = gm9Var;
        this.a = new no3((byte) 8);
        j63 j63Var = j63.h;
        this.b = new tm(300L, this, j63Var);
        this.c = new tm(300L, this, j63Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.b.d(canScrollHorizontally(-1));
        float d2 = this.c.d(canScrollHorizontally(1));
        if (d > 0.0f || d2 > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), ds7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
        if (d > 0.0f || d2 > 0.0f) {
            canvas2.save();
            no3 no3Var = this.a;
            if (d > 0.0f) {
                RectF rectF = ol.P;
                rectF.set(getScrollX(), 0.0f, ol.M(48.0f) + getScrollX(), getHeight());
                no3Var.r(canvas2, rectF, 0, d);
            }
            if (d2 > 0.0f) {
                RectF rectF2 = ol.P;
                rectF2.set((getWidth() + getScrollX()) - ol.M(48.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                no3Var.r(canvas2, rectF2, 2, d2);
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
