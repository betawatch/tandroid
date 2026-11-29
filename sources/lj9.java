// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.HorizontalScrollView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class lj9 extends HorizontalScrollView {
    public final wn3 a;
    public final mn b;
    public final mn c;
    public final /* synthetic */ qj9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj9(qj9 qj9Var, Context context) {
        super(context);
        this.d = qj9Var;
        this.a = new wn3((byte) 8);
        r53 r53Var = r53.h;
        this.b = new mn(300L, this, r53Var);
        this.c = new mn(300L, this, r53Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.b.d(canScrollHorizontally(-1));
        float d2 = this.c.d(canScrollHorizontally(1));
        if (d > 0.0f || d2 > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), op7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
        if (d > 0.0f || d2 > 0.0f) {
            canvas2.save();
            wn3 wn3Var = this.a;
            if (d > 0.0f) {
                RectF rectF = hm.P;
                rectF.set(getScrollX(), 0.0f, hm.L(48.0f) + getScrollX(), getHeight());
                wn3Var.r(canvas2, rectF, 0, d);
            }
            if (d2 > 0.0f) {
                RectF rectF2 = hm.P;
                rectF2.set((getWidth() + getScrollX()) - hm.L(48.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                wn3Var.r(canvas2, rectF2, 2, d2);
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
