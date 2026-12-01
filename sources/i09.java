// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class i09 extends FrameLayout {
    public final /* synthetic */ k09 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i09(k09 k09Var, Context context) {
        super(context);
        this.a = k09Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        k09 k09Var = this.a;
        vn3 vn3Var = k09Var.M;
        RectF rectF = k09Var.N;
        RectF rectF2 = k09Var.O;
        owc owcVar = k09Var.r;
        if (view == owcVar && k09Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, owcVar.getWidth(), owcVar.getHeight());
            owcVar.getMatrix().mapRect(rectF2);
            rectF2.offset(owcVar.getLeft(), owcVar.getTop());
            rectF2.inset(-gl.M(4.0f), -gl.M(4.0f));
            float M = gl.M(28.0f);
            if (rectF2.top < k09Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, k09Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, vn3Var.x(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = k09Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                vn3Var.s(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        k09 k09Var = this.a;
        TextView textView = k09Var.x;
        aw8 aw8Var = k09Var.w;
        owc owcVar = k09Var.r;
        getLocationOnScreen(k09Var.W);
        int i5 = k09Var.I.a;
        int width = getWidth();
        lt5 lt5Var = k09Var.I;
        int g = yo8.g(width - lt5Var.a, lt5Var.c, 2, i5);
        int height = ((getHeight() - k09Var.I.d) - gl.M(16.0f)) - (k09Var.c() ? aw8Var.getMeasuredHeight() : 0);
        aw8Var.layout(g - (aw8Var.getMeasuredWidth() / 2), height, ((aw8Var.getMeasuredWidth() + 1) / 2) + g, aw8Var.getMeasuredHeight() + height);
        int M = gl.M(36.0f) + Math.max(k09Var.I.b, gl.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        k09Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + gl.M(12.0f) : 0) + gl.M(24.0f) + Math.max(k09Var.I.b, gl.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - gl.M(24.0f)) - owcVar.getMeasuredHeight()), (getHeight() - owcVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (owcVar.getMeasuredWidth() / 2);
        owcVar.layout(measuredWidth, max, owcVar.getMeasuredWidth() + measuredWidth, owcVar.getMeasuredHeight() + max);
        k09Var.s.layout(0, 0, getWidth(), getHeight());
        k09Var.n.layout(0, 0, getWidth(), getHeight());
        fl0.d(k09Var.F, this);
        k09Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        k09 k09Var = this.a;
        owc owcVar = k09Var.r;
        lt5 lt5Var = k09Var.I;
        int max = Math.max(1, (size - lt5Var.a) - lt5Var.c);
        k09Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - gl.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(60.0f), TLObject.FLAG_30));
        TextView textView = k09Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - gl.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(gl.M(420.0f), Math.max(1, max - gl.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(k09Var.I.b, gl.m)) - k09Var.I.d) - gl.M(k09Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + gl.M(12.0f) : 0));
        owcVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (owcVar.getMeasuredHeight() > max2) {
            int paddingRight = owcVar.getPaddingRight() + owcVar.getPaddingLeft();
            int paddingBottom = owcVar.getPaddingBottom() + owcVar.getPaddingTop();
            owcVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, owcVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        k09Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        k09Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
