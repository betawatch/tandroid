// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class s69 extends FrameLayout {
    public final /* synthetic */ u69 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s69(u69 u69Var, Context context) {
        super(context);
        this.a = u69Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        u69 u69Var = this.a;
        ue3 ue3Var = u69Var.M;
        RectF rectF = u69Var.N;
        RectF rectF2 = u69Var.O;
        f5d f5dVar = u69Var.r;
        if (view == f5dVar && u69Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, f5dVar.getWidth(), f5dVar.getHeight());
            f5dVar.getMatrix().mapRect(rectF2);
            rectF2.offset(f5dVar.getLeft(), f5dVar.getTop());
            rectF2.inset(-bm.M(4.0f), -bm.M(4.0f));
            float M = bm.M(28.0f);
            if (rectF2.top < u69Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, u69Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, ue3Var.v(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = u69Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                ue3Var.q(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        u69 u69Var = this.a;
        TextView textView = u69Var.x;
        y19 y19Var = u69Var.w;
        f5d f5dVar = u69Var.r;
        getLocationOnScreen(u69Var.W);
        int i5 = u69Var.I.a;
        int width = getWidth();
        hx5 hx5Var = u69Var.I;
        int h = vu8.h(width - hx5Var.a, hx5Var.c, 2, i5);
        int height = ((getHeight() - u69Var.I.d) - bm.M(16.0f)) - (u69Var.c() ? y19Var.getMeasuredHeight() : 0);
        y19Var.layout(h - (y19Var.getMeasuredWidth() / 2), height, ((y19Var.getMeasuredWidth() + 1) / 2) + h, y19Var.getMeasuredHeight() + height);
        int M = bm.M(36.0f) + Math.max(u69Var.I.b, bm.m);
        textView.layout(h - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + h, textView.getMeasuredHeight() + M);
        u69Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + bm.M(12.0f) : 0) + bm.M(24.0f) + Math.max(u69Var.I.b, bm.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - bm.M(24.0f)) - f5dVar.getMeasuredHeight()), (getHeight() - f5dVar.getMeasuredHeight()) / 2));
        int measuredWidth = h - (f5dVar.getMeasuredWidth() / 2);
        f5dVar.layout(measuredWidth, max, f5dVar.getMeasuredWidth() + measuredWidth, f5dVar.getMeasuredHeight() + max);
        u69Var.s.layout(0, 0, getWidth(), getHeight());
        u69Var.n.layout(0, 0, getWidth(), getHeight());
        dm0.d(u69Var.F, this);
        u69Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        u69 u69Var = this.a;
        f5d f5dVar = u69Var.r;
        hx5 hx5Var = u69Var.I;
        int max = Math.max(1, (size - hx5Var.a) - hx5Var.c);
        u69Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - bm.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(60.0f), TLObject.FLAG_30));
        TextView textView = u69Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - bm.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(bm.M(420.0f), Math.max(1, max - bm.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(u69Var.I.b, bm.m)) - u69Var.I.d) - bm.M(u69Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + bm.M(12.0f) : 0));
        f5dVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (f5dVar.getMeasuredHeight() > max2) {
            int paddingRight = f5dVar.getPaddingRight() + f5dVar.getPaddingLeft();
            int paddingBottom = f5dVar.getPaddingBottom() + f5dVar.getPaddingTop();
            f5dVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, f5dVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        u69Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        u69Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
