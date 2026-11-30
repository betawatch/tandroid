// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class fz8 extends FrameLayout {
    public final /* synthetic */ hz8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz8(hz8 hz8Var, Context context) {
        super(context);
        this.a = hz8Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hz8 hz8Var = this.a;
        cn3 cn3Var = hz8Var.M;
        RectF rectF = hz8Var.N;
        RectF rectF2 = hz8Var.O;
        lvc lvcVar = hz8Var.r;
        if (view == lvcVar && hz8Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, lvcVar.getWidth(), lvcVar.getHeight());
            lvcVar.getMatrix().mapRect(rectF2);
            rectF2.offset(lvcVar.getLeft(), lvcVar.getTop());
            rectF2.inset(-hl.M(4.0f), -hl.M(4.0f));
            float M = hl.M(28.0f);
            if (rectF2.top < hz8Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, hz8Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, cn3Var.w(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = hz8Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                cn3Var.r(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        hz8 hz8Var = this.a;
        TextView textView = hz8Var.x;
        xu8 xu8Var = hz8Var.w;
        lvc lvcVar = hz8Var.r;
        getLocationOnScreen(hz8Var.W);
        int i5 = hz8Var.I.a;
        int width = getWidth();
        os5 os5Var = hz8Var.I;
        int g = tn8.g(width - os5Var.a, os5Var.c, 2, i5);
        int height = ((getHeight() - hz8Var.I.d) - hl.M(16.0f)) - (hz8Var.c() ? xu8Var.getMeasuredHeight() : 0);
        xu8Var.layout(g - (xu8Var.getMeasuredWidth() / 2), height, ((xu8Var.getMeasuredWidth() + 1) / 2) + g, xu8Var.getMeasuredHeight() + height);
        int M = hl.M(36.0f) + Math.max(hz8Var.I.b, hl.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        hz8Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + hl.M(12.0f) : 0) + hl.M(24.0f) + Math.max(hz8Var.I.b, hl.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - hl.M(24.0f)) - lvcVar.getMeasuredHeight()), (getHeight() - lvcVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (lvcVar.getMeasuredWidth() / 2);
        lvcVar.layout(measuredWidth, max, lvcVar.getMeasuredWidth() + measuredWidth, lvcVar.getMeasuredHeight() + max);
        hz8Var.s.layout(0, 0, getWidth(), getHeight());
        hz8Var.n.layout(0, 0, getWidth(), getHeight());
        uk0.c(hz8Var.F, this);
        hz8Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        hz8 hz8Var = this.a;
        lvc lvcVar = hz8Var.r;
        os5 os5Var = hz8Var.I;
        int max = Math.max(1, (size - os5Var.a) - os5Var.c);
        hz8Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - hl.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(60.0f), TLObject.FLAG_30));
        TextView textView = hz8Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - hl.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(hl.M(420.0f), Math.max(1, max - hl.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(hz8Var.I.b, hl.m)) - hz8Var.I.d) - hl.M(hz8Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + hl.M(12.0f) : 0));
        lvcVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (lvcVar.getMeasuredHeight() > max2) {
            int paddingRight = lvcVar.getPaddingRight() + lvcVar.getPaddingLeft();
            int paddingBottom = lvcVar.getPaddingBottom() + lvcVar.getPaddingTop();
            lvcVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, lvcVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        hz8Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        hz8Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
