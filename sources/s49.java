// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class s49 extends FrameLayout {
    public final /* synthetic */ u49 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s49(u49 u49Var, Context context) {
        super(context);
        this.a = u49Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        u49 u49Var = this.a;
        jp3 jp3Var = u49Var.M;
        RectF rectF = u49Var.N;
        RectF rectF2 = u49Var.O;
        l1d l1dVar = u49Var.r;
        if (view == l1dVar && u49Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, l1dVar.getWidth(), l1dVar.getHeight());
            l1dVar.getMatrix().mapRect(rectF2);
            rectF2.offset(l1dVar.getLeft(), l1dVar.getTop());
            rectF2.inset(-bm.M(4.0f), -bm.M(4.0f));
            float M = bm.M(28.0f);
            if (rectF2.top < u49Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, u49Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, jp3Var.v(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = u49Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                jp3Var.q(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        u49 u49Var = this.a;
        TextView textView = u49Var.x;
        e09 e09Var = u49Var.w;
        l1d l1dVar = u49Var.r;
        getLocationOnScreen(u49Var.W);
        int i5 = u49Var.I.a;
        int width = getWidth();
        sw5 sw5Var = u49Var.I;
        int g = zs8.g(width - sw5Var.a, sw5Var.c, 2, i5);
        int height = ((getHeight() - u49Var.I.d) - bm.M(16.0f)) - (u49Var.c() ? e09Var.getMeasuredHeight() : 0);
        e09Var.layout(g - (e09Var.getMeasuredWidth() / 2), height, ((e09Var.getMeasuredWidth() + 1) / 2) + g, e09Var.getMeasuredHeight() + height);
        int M = bm.M(36.0f) + Math.max(u49Var.I.b, bm.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        u49Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + bm.M(12.0f) : 0) + bm.M(24.0f) + Math.max(u49Var.I.b, bm.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - bm.M(24.0f)) - l1dVar.getMeasuredHeight()), (getHeight() - l1dVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (l1dVar.getMeasuredWidth() / 2);
        l1dVar.layout(measuredWidth, max, l1dVar.getMeasuredWidth() + measuredWidth, l1dVar.getMeasuredHeight() + max);
        u49Var.s.layout(0, 0, getWidth(), getHeight());
        u49Var.n.layout(0, 0, getWidth(), getHeight());
        em0.d(u49Var.F, this);
        u49Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        u49 u49Var = this.a;
        l1d l1dVar = u49Var.r;
        sw5 sw5Var = u49Var.I;
        int max = Math.max(1, (size - sw5Var.a) - sw5Var.c);
        u49Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - bm.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(60.0f), TLObject.FLAG_30));
        TextView textView = u49Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - bm.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(bm.M(420.0f), Math.max(1, max - bm.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(u49Var.I.b, bm.m)) - u49Var.I.d) - bm.M(u49Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + bm.M(12.0f) : 0));
        l1dVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (l1dVar.getMeasuredHeight() > max2) {
            int paddingRight = l1dVar.getPaddingRight() + l1dVar.getPaddingLeft();
            int paddingBottom = l1dVar.getPaddingBottom() + l1dVar.getPaddingTop();
            l1dVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, l1dVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        u49Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        u49Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
