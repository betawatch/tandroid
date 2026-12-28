// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class h49 extends FrameLayout {
    public final /* synthetic */ j49 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h49(j49 j49Var, Context context) {
        super(context);
        this.a = j49Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        j49 j49Var = this.a;
        bl2 bl2Var = j49Var.P;
        RectF rectF = j49Var.Q;
        RectF rectF2 = j49Var.R;
        oof oofVar = j49Var.r;
        if (view == oofVar && j49Var.N > 0.0f) {
            rectF2.set(0.0f, 0.0f, oofVar.getWidth(), oofVar.getHeight());
            oofVar.getMatrix().mapRect(rectF2);
            rectF2.offset(oofVar.getLeft(), oofVar.getTop());
            rectF2.inset(-nm.M(4.0f), -nm.M(4.0f));
            float M = nm.M(28.0f);
            if (rectF2.top < j49Var.N + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, j49Var.N));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, bl2Var.w(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = j49Var.N;
                rectF.set(f, f2, rectF2.right, M + f2);
                bl2Var.l(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        j49 j49Var = this.a;
        TextView textView = j49Var.x;
        am8 am8Var = j49Var.w;
        oof oofVar = j49Var.r;
        getLocationOnScreen(j49Var.Z);
        int i5 = j49Var.L.a;
        int width = getWidth();
        dx5 dx5Var = j49Var.L;
        int h = vs8.h(width - dx5Var.a, dx5Var.c, 2, i5);
        int height = ((getHeight() - j49Var.L.d) - nm.M(16.0f)) - (j49Var.c() ? am8Var.getMeasuredHeight() : 0);
        am8Var.layout(h - (am8Var.getMeasuredWidth() / 2), height, ((am8Var.getMeasuredWidth() + 1) / 2) + h, am8Var.getMeasuredHeight() + height);
        int M = nm.M(36.0f) + Math.max(j49Var.L.b, nm.m);
        textView.layout(h - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + h, textView.getMeasuredHeight() + M);
        j49Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + nm.M(12.0f) : 0) + nm.M(24.0f) + Math.max(j49Var.L.b, nm.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - nm.M(24.0f)) - oofVar.getMeasuredHeight()), (getHeight() - oofVar.getMeasuredHeight()) / 2));
        int measuredWidth = h - (oofVar.getMeasuredWidth() / 2);
        oofVar.layout(measuredWidth, max, oofVar.getMeasuredWidth() + measuredWidth, oofVar.getMeasuredHeight() + max);
        j49Var.s.layout(0, 0, getWidth(), getHeight());
        j49Var.n.layout(0, 0, getWidth(), getHeight());
        vm0.d(j49Var.I, this);
        j49Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        j49 j49Var = this.a;
        oof oofVar = j49Var.r;
        dx5 dx5Var = j49Var.L;
        int max = Math.max(1, (size - dx5Var.a) - dx5Var.c);
        j49Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - nm.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(60.0f), TLObject.FLAG_30));
        TextView textView = j49Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - nm.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(nm.M(420.0f), Math.max(1, max - nm.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(j49Var.L.b, nm.m)) - j49Var.L.d) - nm.M(j49Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + nm.M(12.0f) : 0));
        oofVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (oofVar.getMeasuredHeight() > max2) {
            int paddingRight = oofVar.getPaddingRight() + oofVar.getPaddingLeft();
            int paddingBottom = oofVar.getPaddingBottom() + oofVar.getPaddingTop();
            oofVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, oofVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        j49Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        j49Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
