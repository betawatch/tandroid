// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.HorizontalScrollView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class fx9 extends HorizontalScrollView {
    public final z63 a;
    public final io b;
    public final io c;
    public final /* synthetic */ kx9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx9(kx9 kx9Var, Context context) {
        super(context);
        this.d = kx9Var;
        this.a = new z63((byte) 13);
        k93 k93Var = k93.h;
        this.b = new io(300L, this, k93Var);
        this.c = new io(300L, this, k93Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.b.e(canScrollHorizontally(-1));
        float e2 = this.c.e(canScrollHorizontally(1));
        if (e > 0.0f || e2 > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), v28.d4, 31);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
        if (e > 0.0f || e2 > 0.0f) {
            canvas2.save();
            z63 z63Var = this.a;
            if (e > 0.0f) {
                RectF rectF = cn.P;
                rectF.set(getScrollX(), 0.0f, cn.M(48.0f) + getScrollX(), getHeight());
                z63Var.l(canvas2, rectF, 0, e);
            }
            if (e2 > 0.0f) {
                RectF rectF2 = cn.P;
                rectF2.set((getWidth() + getScrollX()) - cn.M(48.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                z63Var.l(canvas2, rectF2, 2, e2);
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
