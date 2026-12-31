// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.HorizontalScrollView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class uk9 extends HorizontalScrollView {
    public final oh2 a;
    public final un b;
    public final un c;
    public final /* synthetic */ zk9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk9(zk9 zk9Var, Context context) {
        super(context);
        this.d = zk9Var;
        this.a = new oh2((byte) 20);
        t43 t43Var = t43.h;
        this.b = new un(300L, this, t43Var);
        this.c = new un(300L, this, t43Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.b.e(canScrollHorizontally(-1));
        float e2 = this.c.e(canScrollHorizontally(1));
        if (e > 0.0f || e2 > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), ws7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
        if (e > 0.0f || e2 > 0.0f) {
            canvas2.save();
            oh2 oh2Var = this.a;
            if (e > 0.0f) {
                RectF rectF = pm.P;
                rectF.set(getScrollX(), 0.0f, pm.M(48.0f) + getScrollX(), getHeight());
                oh2Var.l(canvas2, rectF, 0, e);
            }
            if (e2 > 0.0f) {
                RectF rectF2 = pm.P;
                rectF2.set((getWidth() + getScrollX()) - pm.M(48.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                oh2Var.l(canvas2, rectF2, 2, e2);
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
        int i3 = this.d.o0;
        if (mode == Integer.MIN_VALUE) {
            i3 = Math.min(i3, View.MeasureSpec.getSize(i));
        }
        setMeasuredDimension(Math.min(measuredWidth, i3), getMeasuredHeight());
    }
}
