// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.HorizontalScrollView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class cm9 extends HorizontalScrollView {
    public final oo3 a;
    public final um b;
    public final um c;
    public final /* synthetic */ hm9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm9(hm9 hm9Var, Context context) {
        super(context);
        this.d = hm9Var;
        this.a = new oo3((byte) 8);
        k63 k63Var = k63.h;
        this.b = new um(300L, this, k63Var);
        this.c = new um(300L, this, k63Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.b.d(canScrollHorizontally(-1));
        float d2 = this.c.d(canScrollHorizontally(1));
        if (d > 0.0f || d2 > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), es7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
        if (d > 0.0f || d2 > 0.0f) {
            canvas2.save();
            oo3 oo3Var = this.a;
            if (d > 0.0f) {
                RectF rectF = pl.P;
                rectF.set(getScrollX(), 0.0f, pl.M(48.0f) + getScrollX(), getHeight());
                oo3Var.r(canvas2, rectF, 0, d);
            }
            if (d2 > 0.0f) {
                RectF rectF2 = pl.P;
                rectF2.set((getWidth() + getScrollX()) - pl.M(48.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                oo3Var.r(canvas2, rectF2, 2, d2);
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
