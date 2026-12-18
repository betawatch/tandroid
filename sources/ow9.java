// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.HorizontalScrollView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ow9 extends HorizontalScrollView {
    public final re3 a;
    public final hn b;
    public final hn c;
    public final /* synthetic */ tw9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow9(tw9 tw9Var, Context context) {
        super(context);
        this.d = tw9Var;
        this.a = new re3((byte) 12);
        i83 i83Var = i83.h;
        this.b = new hn(300L, this, i83Var);
        this.c = new hn(300L, this, i83Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.b.d(canScrollHorizontally(-1));
        float d2 = this.c.d(canScrollHorizontally(1));
        if (d > 0.0f || d2 > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), v18.d4, 31);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
        if (d > 0.0f || d2 > 0.0f) {
            canvas2.save();
            re3 re3Var = this.a;
            if (d > 0.0f) {
                RectF rectF = cm.P;
                rectF.set(getScrollX(), 0.0f, cm.M(48.0f) + getScrollX(), getHeight());
                re3Var.n(canvas2, rectF, 0, d);
            }
            if (d2 > 0.0f) {
                RectF rectF2 = cm.P;
                rectF2.set((getWidth() + getScrollX()) - cm.M(48.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                re3Var.n(canvas2, rectF2, 2, d2);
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
