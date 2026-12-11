// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.HorizontalScrollView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class fo9 extends HorizontalScrollView {
    public final wo3 a;
    public final fn b;
    public final fn c;
    public final /* synthetic */ ko9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo9(ko9 ko9Var, Context context) {
        super(context);
        this.d = ko9Var;
        this.a = new wo3((byte) 8);
        r63 r63Var = r63.h;
        this.b = new fn(300L, this, r63Var);
        this.c = new fn(300L, this, r63Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.b.d(canScrollHorizontally(-1));
        float d2 = this.c.d(canScrollHorizontally(1));
        if (d > 0.0f || d2 > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), ru7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
        if (d > 0.0f || d2 > 0.0f) {
            canvas2.save();
            wo3 wo3Var = this.a;
            if (d > 0.0f) {
                RectF rectF = am.P;
                rectF.set(getScrollX(), 0.0f, am.M(48.0f) + getScrollX(), getHeight());
                wo3Var.r(canvas2, rectF, 0, d);
            }
            if (d2 > 0.0f) {
                RectF rectF2 = am.P;
                rectF2.set((getWidth() + getScrollX()) - am.M(48.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                wo3Var.r(canvas2, rectF2, 2, d2);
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
