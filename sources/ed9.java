// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ed9 extends FrameLayout {
    public final /* synthetic */ gd9 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed9(gd9 gd9Var, Context context) {
        super(context);
        this.a = gd9Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        gd9 gd9Var = this.a;
        t63 t63Var = gd9Var.P;
        RectF rectF = gd9Var.Q;
        RectF rectF2 = gd9Var.R;
        cye cyeVar = gd9Var.r;
        if (view == cyeVar && gd9Var.N > 0.0f) {
            rectF2.set(0.0f, 0.0f, cyeVar.getWidth(), cyeVar.getHeight());
            cyeVar.getMatrix().mapRect(rectF2);
            rectF2.offset(cyeVar.getLeft(), cyeVar.getTop());
            rectF2.inset(-an.M(4.0f), -an.M(4.0f));
            float M = an.M(28.0f);
            if (rectF2.top < gd9Var.N + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, gd9Var.N));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, t63Var.s(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = gd9Var.N;
                rectF.set(f, f2, rectF2.right, M + f2);
                t63Var.l(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        gd9 gd9Var = this.a;
        TextView textView = gd9Var.x;
        k79 k79Var = gd9Var.w;
        cye cyeVar = gd9Var.r;
        getLocationOnScreen(gd9Var.Z);
        int i5 = gd9Var.L.a;
        int width = getWidth();
        t26 t26Var = gd9Var.L;
        int h = g19.h(width - t26Var.a, t26Var.c, 2, i5);
        int height = ((getHeight() - gd9Var.L.d) - an.M(16.0f)) - (gd9Var.c() ? k79Var.getMeasuredHeight() : 0);
        k79Var.layout(h - (k79Var.getMeasuredWidth() / 2), height, ((k79Var.getMeasuredWidth() + 1) / 2) + h, k79Var.getMeasuredHeight() + height);
        int M = an.M(36.0f) + Math.max(gd9Var.L.b, an.m);
        textView.layout(h - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + h, textView.getMeasuredHeight() + M);
        gd9Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + an.M(12.0f) : 0) + an.M(24.0f) + Math.max(gd9Var.L.b, an.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - an.M(24.0f)) - cyeVar.getMeasuredHeight()), (getHeight() - cyeVar.getMeasuredHeight()) / 2));
        int measuredWidth = h - (cyeVar.getMeasuredWidth() / 2);
        cyeVar.layout(measuredWidth, max, cyeVar.getMeasuredWidth() + measuredWidth, cyeVar.getMeasuredHeight() + max);
        gd9Var.s.layout(0, 0, getWidth(), getHeight());
        gd9Var.n.layout(0, 0, getWidth(), getHeight());
        rn0.d(gd9Var.I, this);
        gd9Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        gd9 gd9Var = this.a;
        cye cyeVar = gd9Var.r;
        t26 t26Var = gd9Var.L;
        int max = Math.max(1, (size - t26Var.a) - t26Var.c);
        gd9Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - an.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(60.0f), TLObject.FLAG_30));
        TextView textView = gd9Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - an.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(an.M(420.0f), Math.max(1, max - an.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(gd9Var.L.b, an.m)) - gd9Var.L.d) - an.M(gd9Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + an.M(12.0f) : 0));
        cyeVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (cyeVar.getMeasuredHeight() > max2) {
            int paddingRight = cyeVar.getPaddingRight() + cyeVar.getPaddingLeft();
            int paddingBottom = cyeVar.getPaddingBottom() + cyeVar.getPaddingTop();
            cyeVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, cyeVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        gd9Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        gd9Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
