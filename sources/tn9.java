// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.HorizontalScrollView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class tn9 extends HorizontalScrollView {
    public final uo3 a;
    public final zm b;
    public final zm c;
    public final /* synthetic */ yn9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tn9(yn9 yn9Var, Context context) {
        super(context);
        this.d = yn9Var;
        this.a = new uo3((byte) 8);
        n63 n63Var = n63.h;
        this.b = new zm(300L, this, n63Var);
        this.c = new zm(300L, this, n63Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.b.d(canScrollHorizontally(-1));
        float d2 = this.c.d(canScrollHorizontally(1));
        if (d > 0.0f || d2 > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), yt7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
        if (d > 0.0f || d2 > 0.0f) {
            canvas2.save();
            uo3 uo3Var = this.a;
            if (d > 0.0f) {
                RectF rectF = ul.P;
                rectF.set(getScrollX(), 0.0f, ul.M(48.0f) + getScrollX(), getHeight());
                uo3Var.r(canvas2, rectF, 0, d);
            }
            if (d2 > 0.0f) {
                RectF rectF2 = ul.P;
                rectF2.set((getWidth() + getScrollX()) - ul.M(48.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                uo3Var.r(canvas2, rectF2, 2, d2);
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
