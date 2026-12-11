// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class q39 extends FrameLayout {
    public final /* synthetic */ s39 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q39(s39 s39Var, Context context) {
        super(context);
        this.a = s39Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        s39 s39Var = this.a;
        wo3 wo3Var = s39Var.M;
        RectF rectF = s39Var.N;
        RectF rectF2 = s39Var.O;
        tzc tzcVar = s39Var.r;
        if (view == tzcVar && s39Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, tzcVar.getWidth(), tzcVar.getHeight());
            tzcVar.getMatrix().mapRect(rectF2);
            rectF2.offset(tzcVar.getLeft(), tzcVar.getTop());
            rectF2.inset(-am.M(4.0f), -am.M(4.0f));
            float M = am.M(28.0f);
            if (rectF2.top < s39Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, s39Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, wo3Var.w(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = s39Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                wo3Var.r(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        s39 s39Var = this.a;
        TextView textView = s39Var.x;
        dz8 dz8Var = s39Var.w;
        tzc tzcVar = s39Var.r;
        getLocationOnScreen(s39Var.W);
        int i5 = s39Var.I.a;
        int width = getWidth();
        xv5 xv5Var = s39Var.I;
        int g = zr8.g(width - xv5Var.a, xv5Var.c, 2, i5);
        int height = ((getHeight() - s39Var.I.d) - am.M(16.0f)) - (s39Var.c() ? dz8Var.getMeasuredHeight() : 0);
        dz8Var.layout(g - (dz8Var.getMeasuredWidth() / 2), height, ((dz8Var.getMeasuredWidth() + 1) / 2) + g, dz8Var.getMeasuredHeight() + height);
        int M = am.M(36.0f) + Math.max(s39Var.I.b, am.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        s39Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + am.M(12.0f) : 0) + am.M(24.0f) + Math.max(s39Var.I.b, am.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - am.M(24.0f)) - tzcVar.getMeasuredHeight()), (getHeight() - tzcVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (tzcVar.getMeasuredWidth() / 2);
        tzcVar.layout(measuredWidth, max, tzcVar.getMeasuredWidth() + measuredWidth, tzcVar.getMeasuredHeight() + max);
        s39Var.s.layout(0, 0, getWidth(), getHeight());
        s39Var.n.layout(0, 0, getWidth(), getHeight());
        em0.d(s39Var.F, this);
        s39Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        s39 s39Var = this.a;
        tzc tzcVar = s39Var.r;
        xv5 xv5Var = s39Var.I;
        int max = Math.max(1, (size - xv5Var.a) - xv5Var.c);
        s39Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - am.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(60.0f), TLObject.FLAG_30));
        TextView textView = s39Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - am.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(am.M(420.0f), Math.max(1, max - am.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(s39Var.I.b, am.m)) - s39Var.I.d) - am.M(s39Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + am.M(12.0f) : 0));
        tzcVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (tzcVar.getMeasuredHeight() > max2) {
            int paddingRight = tzcVar.getPaddingRight() + tzcVar.getPaddingLeft();
            int paddingBottom = tzcVar.getPaddingBottom() + tzcVar.getPaddingTop();
            tzcVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, tzcVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        s39Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        s39Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
