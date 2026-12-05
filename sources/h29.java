// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class h29 extends FrameLayout {
    public final /* synthetic */ j29 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h29(j29 j29Var, Context context) {
        super(context);
        this.a = j29Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        j29 j29Var = this.a;
        oo3 oo3Var = j29Var.M;
        RectF rectF = j29Var.N;
        RectF rectF2 = j29Var.O;
        czc czcVar = j29Var.r;
        if (view == czcVar && j29Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, czcVar.getWidth(), czcVar.getHeight());
            czcVar.getMatrix().mapRect(rectF2);
            rectF2.offset(czcVar.getLeft(), czcVar.getTop());
            rectF2.inset(-pl.M(4.0f), -pl.M(4.0f));
            float M = pl.M(28.0f);
            if (rectF2.top < j29Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, j29Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, oo3Var.w(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = j29Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                oo3Var.r(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        j29 j29Var = this.a;
        TextView textView = j29Var.x;
        yx8 yx8Var = j29Var.w;
        czc czcVar = j29Var.r;
        getLocationOnScreen(j29Var.W);
        int i5 = j29Var.I.a;
        int width = getWidth();
        nu5 nu5Var = j29Var.I;
        int g = xq8.g(width - nu5Var.a, nu5Var.c, 2, i5);
        int height = ((getHeight() - j29Var.I.d) - pl.M(16.0f)) - (j29Var.c() ? yx8Var.getMeasuredHeight() : 0);
        yx8Var.layout(g - (yx8Var.getMeasuredWidth() / 2), height, ((yx8Var.getMeasuredWidth() + 1) / 2) + g, yx8Var.getMeasuredHeight() + height);
        int M = pl.M(36.0f) + Math.max(j29Var.I.b, pl.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        j29Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + pl.M(12.0f) : 0) + pl.M(24.0f) + Math.max(j29Var.I.b, pl.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - pl.M(24.0f)) - czcVar.getMeasuredHeight()), (getHeight() - czcVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (czcVar.getMeasuredWidth() / 2);
        czcVar.layout(measuredWidth, max, czcVar.getMeasuredWidth() + measuredWidth, czcVar.getMeasuredHeight() + max);
        j29Var.s.layout(0, 0, getWidth(), getHeight());
        j29Var.n.layout(0, 0, getWidth(), getHeight());
        sl0.d(j29Var.F, this);
        j29Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        j29 j29Var = this.a;
        czc czcVar = j29Var.r;
        nu5 nu5Var = j29Var.I;
        int max = Math.max(1, (size - nu5Var.a) - nu5Var.c);
        j29Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - pl.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(60.0f), TLObject.FLAG_30));
        TextView textView = j29Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - pl.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(pl.M(420.0f), Math.max(1, max - pl.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(j29Var.I.b, pl.m)) - j29Var.I.d) - pl.M(j29Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + pl.M(12.0f) : 0));
        czcVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (czcVar.getMeasuredHeight() > max2) {
            int paddingRight = czcVar.getPaddingRight() + czcVar.getPaddingLeft();
            int paddingBottom = czcVar.getPaddingBottom() + czcVar.getPaddingTop();
            czcVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, czcVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        j29Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        j29Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
