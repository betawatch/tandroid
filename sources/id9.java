// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class id9 extends FrameLayout {
    public final /* synthetic */ kd9 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id9(kd9 kd9Var, Context context) {
        super(context);
        this.a = kd9Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        kd9 kd9Var = this.a;
        b73 b73Var = kd9Var.P;
        RectF rectF = kd9Var.Q;
        RectF rectF2 = kd9Var.R;
        ved vedVar = kd9Var.r;
        if (view == vedVar && kd9Var.N > 0.0f) {
            rectF2.set(0.0f, 0.0f, vedVar.getWidth(), vedVar.getHeight());
            vedVar.getMatrix().mapRect(rectF2);
            rectF2.offset(vedVar.getLeft(), vedVar.getTop());
            rectF2.inset(-cn.M(4.0f), -cn.M(4.0f));
            float M = cn.M(28.0f);
            if (rectF2.top < kd9Var.N + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, kd9Var.N));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, b73Var.s(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = kd9Var.N;
                rectF.set(f, f2, rectF2.right, M + f2);
                b73Var.l(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        kd9 kd9Var = this.a;
        TextView textView = kd9Var.x;
        p89 p89Var = kd9Var.w;
        ved vedVar = kd9Var.r;
        getLocationOnScreen(kd9Var.Z);
        int i5 = kd9Var.L.a;
        int width = getWidth();
        b36 b36Var = kd9Var.L;
        int h = j19.h(width - b36Var.a, b36Var.c, 2, i5);
        int height = ((getHeight() - kd9Var.L.d) - cn.M(16.0f)) - (kd9Var.c() ? p89Var.getMeasuredHeight() : 0);
        p89Var.layout(h - (p89Var.getMeasuredWidth() / 2), height, ((p89Var.getMeasuredWidth() + 1) / 2) + h, p89Var.getMeasuredHeight() + height);
        int M = cn.M(36.0f) + Math.max(kd9Var.L.b, cn.m);
        textView.layout(h - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + h, textView.getMeasuredHeight() + M);
        kd9Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + cn.M(12.0f) : 0) + cn.M(24.0f) + Math.max(kd9Var.L.b, cn.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - cn.M(24.0f)) - vedVar.getMeasuredHeight()), (getHeight() - vedVar.getMeasuredHeight()) / 2));
        int measuredWidth = h - (vedVar.getMeasuredWidth() / 2);
        vedVar.layout(measuredWidth, max, vedVar.getMeasuredWidth() + measuredWidth, vedVar.getMeasuredHeight() + max);
        kd9Var.s.layout(0, 0, getWidth(), getHeight());
        kd9Var.n.layout(0, 0, getWidth(), getHeight());
        vn0.d(kd9Var.I, this);
        kd9Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        kd9 kd9Var = this.a;
        ved vedVar = kd9Var.r;
        b36 b36Var = kd9Var.L;
        int max = Math.max(1, (size - b36Var.a) - b36Var.c);
        kd9Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - cn.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(60.0f), TLObject.FLAG_30));
        TextView textView = kd9Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - cn.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(cn.M(420.0f), Math.max(1, max - cn.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(kd9Var.L.b, cn.m)) - kd9Var.L.d) - cn.M(kd9Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + cn.M(12.0f) : 0));
        vedVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (vedVar.getMeasuredHeight() > max2) {
            int paddingRight = vedVar.getPaddingRight() + vedVar.getPaddingLeft();
            int paddingBottom = vedVar.getPaddingBottom() + vedVar.getPaddingTop();
            vedVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, vedVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        kd9Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        kd9Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
