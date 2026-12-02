// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class j09 extends FrameLayout {
    public final /* synthetic */ l09 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j09(l09 l09Var, Context context) {
        super(context);
        this.a = l09Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        l09 l09Var = this.a;
        un3 un3Var = l09Var.M;
        RectF rectF = l09Var.N;
        RectF rectF2 = l09Var.O;
        pwc pwcVar = l09Var.r;
        if (view == pwcVar && l09Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, pwcVar.getWidth(), pwcVar.getHeight());
            pwcVar.getMatrix().mapRect(rectF2);
            rectF2.offset(pwcVar.getLeft(), pwcVar.getTop());
            rectF2.inset(-gl.M(4.0f), -gl.M(4.0f));
            float M = gl.M(28.0f);
            if (rectF2.top < l09Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, l09Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, un3Var.x(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = l09Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                un3Var.s(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        l09 l09Var = this.a;
        TextView textView = l09Var.x;
        bw8 bw8Var = l09Var.w;
        pwc pwcVar = l09Var.r;
        getLocationOnScreen(l09Var.W);
        int i5 = l09Var.I.a;
        int width = getWidth();
        kt5 kt5Var = l09Var.I;
        int g = zo8.g(width - kt5Var.a, kt5Var.c, 2, i5);
        int height = ((getHeight() - l09Var.I.d) - gl.M(16.0f)) - (l09Var.c() ? bw8Var.getMeasuredHeight() : 0);
        bw8Var.layout(g - (bw8Var.getMeasuredWidth() / 2), height, ((bw8Var.getMeasuredWidth() + 1) / 2) + g, bw8Var.getMeasuredHeight() + height);
        int M = gl.M(36.0f) + Math.max(l09Var.I.b, gl.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        l09Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + gl.M(12.0f) : 0) + gl.M(24.0f) + Math.max(l09Var.I.b, gl.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - gl.M(24.0f)) - pwcVar.getMeasuredHeight()), (getHeight() - pwcVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (pwcVar.getMeasuredWidth() / 2);
        pwcVar.layout(measuredWidth, max, pwcVar.getMeasuredWidth() + measuredWidth, pwcVar.getMeasuredHeight() + max);
        l09Var.s.layout(0, 0, getWidth(), getHeight());
        l09Var.n.layout(0, 0, getWidth(), getHeight());
        fl0.d(l09Var.F, this);
        l09Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        l09 l09Var = this.a;
        pwc pwcVar = l09Var.r;
        kt5 kt5Var = l09Var.I;
        int max = Math.max(1, (size - kt5Var.a) - kt5Var.c);
        l09Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - gl.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(60.0f), TLObject.FLAG_30));
        TextView textView = l09Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - gl.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(gl.M(420.0f), Math.max(1, max - gl.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(l09Var.I.b, gl.m)) - l09Var.I.d) - gl.M(l09Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + gl.M(12.0f) : 0));
        pwcVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (pwcVar.getMeasuredHeight() > max2) {
            int paddingRight = pwcVar.getPaddingRight() + pwcVar.getPaddingLeft();
            int paddingBottom = pwcVar.getPaddingBottom() + pwcVar.getPaddingTop();
            pwcVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, pwcVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        l09Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        l09Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
