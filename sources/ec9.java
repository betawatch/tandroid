// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ec9 extends FrameLayout {
    public final /* synthetic */ gc9 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec9(gc9 gc9Var, Context context) {
        super(context);
        this.a = gc9Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        gc9 gc9Var = this.a;
        s63 s63Var = gc9Var.P;
        RectF rectF = gc9Var.Q;
        RectF rectF2 = gc9Var.R;
        nwe nweVar = gc9Var.r;
        if (view == nweVar && gc9Var.N > 0.0f) {
            rectF2.set(0.0f, 0.0f, nweVar.getWidth(), nweVar.getHeight());
            nweVar.getMatrix().mapRect(rectF2);
            rectF2.offset(nweVar.getLeft(), nweVar.getTop());
            rectF2.inset(-an.M(4.0f), -an.M(4.0f));
            float M = an.M(28.0f);
            if (rectF2.top < gc9Var.N + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, gc9Var.N));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, s63Var.s(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = gc9Var.N;
                rectF.set(f, f2, rectF2.right, M + f2);
                s63Var.l(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        gc9 gc9Var = this.a;
        TextView textView = gc9Var.x;
        l69 l69Var = gc9Var.w;
        nwe nweVar = gc9Var.r;
        getLocationOnScreen(gc9Var.Z);
        int i5 = gc9Var.L.a;
        int width = getWidth();
        r26 r26Var = gc9Var.L;
        int h = g09.h(width - r26Var.a, r26Var.c, 2, i5);
        int height = ((getHeight() - gc9Var.L.d) - an.M(16.0f)) - (gc9Var.c() ? l69Var.getMeasuredHeight() : 0);
        l69Var.layout(h - (l69Var.getMeasuredWidth() / 2), height, ((l69Var.getMeasuredWidth() + 1) / 2) + h, l69Var.getMeasuredHeight() + height);
        int M = an.M(36.0f) + Math.max(gc9Var.L.b, an.m);
        textView.layout(h - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + h, textView.getMeasuredHeight() + M);
        gc9Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + an.M(12.0f) : 0) + an.M(24.0f) + Math.max(gc9Var.L.b, an.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - an.M(24.0f)) - nweVar.getMeasuredHeight()), (getHeight() - nweVar.getMeasuredHeight()) / 2));
        int measuredWidth = h - (nweVar.getMeasuredWidth() / 2);
        nweVar.layout(measuredWidth, max, nweVar.getMeasuredWidth() + measuredWidth, nweVar.getMeasuredHeight() + max);
        gc9Var.s.layout(0, 0, getWidth(), getHeight());
        gc9Var.n.layout(0, 0, getWidth(), getHeight());
        rn0.d(gc9Var.I, this);
        gc9Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        gc9 gc9Var = this.a;
        nwe nweVar = gc9Var.r;
        r26 r26Var = gc9Var.L;
        int max = Math.max(1, (size - r26Var.a) - r26Var.c);
        gc9Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - an.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(60.0f), TLObject.FLAG_30));
        TextView textView = gc9Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - an.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(an.M(420.0f), Math.max(1, max - an.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(gc9Var.L.b, an.m)) - gc9Var.L.d) - an.M(gc9Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + an.M(12.0f) : 0));
        nweVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (nweVar.getMeasuredHeight() > max2) {
            int paddingRight = nweVar.getPaddingRight() + nweVar.getPaddingLeft();
            int paddingBottom = nweVar.getPaddingBottom() + nweVar.getPaddingTop();
            nweVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, nweVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        gc9Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        gc9Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
