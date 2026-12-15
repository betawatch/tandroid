// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.HorizontalScrollView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class pp9 extends HorizontalScrollView {
    public final lp3 a;
    public final gn b;
    public final gn c;
    public final /* synthetic */ up9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp9(up9 up9Var, Context context) {
        super(context);
        this.d = up9Var;
        this.a = new lp3((byte) 8);
        f73 f73Var = f73.h;
        this.b = new gn(300L, this, f73Var);
        this.c = new gn(300L, this, f73Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.b.d(canScrollHorizontally(-1));
        float d2 = this.c.d(canScrollHorizontally(1));
        if (d > 0.0f || d2 > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), sv7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
        if (d > 0.0f || d2 > 0.0f) {
            canvas2.save();
            lp3 lp3Var = this.a;
            if (d > 0.0f) {
                RectF rectF = bm.P;
                rectF.set(getScrollX(), 0.0f, bm.M(48.0f) + getScrollX(), getHeight());
                lp3Var.q(canvas2, rectF, 0, d);
            }
            if (d2 > 0.0f) {
                RectF rectF2 = bm.P;
                rectF2.set((getWidth() + getScrollX()) - bm.M(48.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                lp3Var.q(canvas2, rectF2, 2, d2);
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
