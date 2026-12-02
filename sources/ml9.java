// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.HorizontalScrollView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class ml9 extends HorizontalScrollView {
    public final un3 a;
    public final lm b;
    public final lm c;
    public final /* synthetic */ rl9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml9(rl9 rl9Var, Context context) {
        super(context);
        this.d = rl9Var;
        this.a = new un3((byte) 8);
        q53 q53Var = q53.h;
        this.b = new lm(300L, this, q53Var);
        this.c = new lm(300L, this, q53Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.b.d(canScrollHorizontally(-1));
        float d2 = this.c.d(canScrollHorizontally(1));
        if (d > 0.0f || d2 > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), or7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
        if (d > 0.0f || d2 > 0.0f) {
            canvas2.save();
            un3 un3Var = this.a;
            if (d > 0.0f) {
                RectF rectF = gl.P;
                rectF.set(getScrollX(), 0.0f, gl.M(48.0f) + getScrollX(), getHeight());
                un3Var.s(canvas2, rectF, 0, d);
            }
            if (d2 > 0.0f) {
                RectF rectF2 = gl.P;
                rectF2.set((getWidth() + getScrollX()) - gl.M(48.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                un3Var.s(canvas2, rectF2, 2, d2);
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
