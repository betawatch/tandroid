// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class qb9 extends FrameLayout {
    public final /* synthetic */ sb9 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb9(sb9 sb9Var, Context context) {
        super(context);
        this.a = sb9Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        sb9 sb9Var = this.a;
        re3 re3Var = sb9Var.P;
        RectF rectF = sb9Var.Q;
        RectF rectF2 = sb9Var.R;
        hcd hcdVar = sb9Var.r;
        if (view == hcdVar && sb9Var.N > 0.0f) {
            rectF2.set(0.0f, 0.0f, hcdVar.getWidth(), hcdVar.getHeight());
            hcdVar.getMatrix().mapRect(rectF2);
            rectF2.offset(hcdVar.getLeft(), hcdVar.getTop());
            rectF2.inset(-cm.M(4.0f), -cm.M(4.0f));
            float M = cm.M(28.0f);
            if (rectF2.top < sb9Var.N + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, sb9Var.N));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, re3Var.u(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = sb9Var.N;
                rectF.set(f, f2, rectF2.right, M + f2);
                re3Var.n(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        sb9 sb9Var = this.a;
        TextView textView = sb9Var.x;
        d79 d79Var = sb9Var.w;
        hcd hcdVar = sb9Var.r;
        getLocationOnScreen(sb9Var.Z);
        int i5 = sb9Var.L.a;
        int width = getWidth();
        u16 u16Var = sb9Var.L;
        int g = wz8.g(width - u16Var.a, u16Var.c, 2, i5);
        int height = ((getHeight() - sb9Var.L.d) - cm.M(16.0f)) - (sb9Var.c() ? d79Var.getMeasuredHeight() : 0);
        d79Var.layout(g - (d79Var.getMeasuredWidth() / 2), height, ((d79Var.getMeasuredWidth() + 1) / 2) + g, d79Var.getMeasuredHeight() + height);
        int M = cm.M(36.0f) + Math.max(sb9Var.L.b, cm.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        sb9Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + cm.M(12.0f) : 0) + cm.M(24.0f) + Math.max(sb9Var.L.b, cm.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - cm.M(24.0f)) - hcdVar.getMeasuredHeight()), (getHeight() - hcdVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (hcdVar.getMeasuredWidth() / 2);
        hcdVar.layout(measuredWidth, max, hcdVar.getMeasuredWidth() + measuredWidth, hcdVar.getMeasuredHeight() + max);
        sb9Var.s.layout(0, 0, getWidth(), getHeight());
        sb9Var.n.layout(0, 0, getWidth(), getHeight());
        um0.d(sb9Var.I, this);
        sb9Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        sb9 sb9Var = this.a;
        hcd hcdVar = sb9Var.r;
        u16 u16Var = sb9Var.L;
        int max = Math.max(1, (size - u16Var.a) - u16Var.c);
        sb9Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - cm.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(60.0f), TLObject.FLAG_30));
        TextView textView = sb9Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - cm.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(cm.M(420.0f), Math.max(1, max - cm.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(sb9Var.L.b, cm.m)) - sb9Var.L.d) - cm.M(sb9Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + cm.M(12.0f) : 0));
        hcdVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (hcdVar.getMeasuredHeight() > max2) {
            int paddingRight = hcdVar.getPaddingRight() + hcdVar.getPaddingLeft();
            int paddingBottom = hcdVar.getPaddingBottom() + hcdVar.getPaddingTop();
            hcdVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, hcdVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        sb9Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        sb9Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
