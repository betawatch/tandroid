// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class a19 extends FrameLayout {
    public final /* synthetic */ c19 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a19(c19 c19Var, Context context) {
        super(context);
        this.a = c19Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        c19 c19Var = this.a;
        no3 no3Var = c19Var.M;
        RectF rectF = c19Var.N;
        RectF rectF2 = c19Var.O;
        lxc lxcVar = c19Var.r;
        if (view == lxcVar && c19Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, lxcVar.getWidth(), lxcVar.getHeight());
            lxcVar.getMatrix().mapRect(rectF2);
            rectF2.offset(lxcVar.getLeft(), lxcVar.getTop());
            rectF2.inset(-ol.M(4.0f), -ol.M(4.0f));
            float M = ol.M(28.0f);
            if (rectF2.top < c19Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, c19Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, no3Var.w(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = c19Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                no3Var.r(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        c19 c19Var = this.a;
        TextView textView = c19Var.x;
        sw8 sw8Var = c19Var.w;
        lxc lxcVar = c19Var.r;
        getLocationOnScreen(c19Var.W);
        int i5 = c19Var.I.a;
        int width = getWidth();
        fu5 fu5Var = c19Var.I;
        int g = op8.g(width - fu5Var.a, fu5Var.c, 2, i5);
        int height = ((getHeight() - c19Var.I.d) - ol.M(16.0f)) - (c19Var.c() ? sw8Var.getMeasuredHeight() : 0);
        sw8Var.layout(g - (sw8Var.getMeasuredWidth() / 2), height, ((sw8Var.getMeasuredWidth() + 1) / 2) + g, sw8Var.getMeasuredHeight() + height);
        int M = ol.M(36.0f) + Math.max(c19Var.I.b, ol.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        c19Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + ol.M(12.0f) : 0) + ol.M(24.0f) + Math.max(c19Var.I.b, ol.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - ol.M(24.0f)) - lxcVar.getMeasuredHeight()), (getHeight() - lxcVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (lxcVar.getMeasuredWidth() / 2);
        lxcVar.layout(measuredWidth, max, lxcVar.getMeasuredWidth() + measuredWidth, lxcVar.getMeasuredHeight() + max);
        c19Var.s.layout(0, 0, getWidth(), getHeight());
        c19Var.n.layout(0, 0, getWidth(), getHeight());
        rl0.d(c19Var.F, this);
        c19Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        c19 c19Var = this.a;
        lxc lxcVar = c19Var.r;
        fu5 fu5Var = c19Var.I;
        int max = Math.max(1, (size - fu5Var.a) - fu5Var.c);
        c19Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - ol.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(60.0f), TLObject.FLAG_30));
        TextView textView = c19Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - ol.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(ol.M(420.0f), Math.max(1, max - ol.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(c19Var.I.b, ol.m)) - c19Var.I.d) - ol.M(c19Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + ol.M(12.0f) : 0));
        lxcVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (lxcVar.getMeasuredHeight() > max2) {
            int paddingRight = lxcVar.getPaddingRight() + lxcVar.getPaddingLeft();
            int paddingBottom = lxcVar.getPaddingBottom() + lxcVar.getPaddingTop();
            lxcVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, lxcVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        c19Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        c19Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
