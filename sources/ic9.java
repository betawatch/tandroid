// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ic9 extends FrameLayout {
    public final /* synthetic */ kc9 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic9(kc9 kc9Var, Context context) {
        super(context);
        this.a = kc9Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        kc9 kc9Var = this.a;
        z63 z63Var = kc9Var.P;
        RectF rectF = kc9Var.Q;
        RectF rectF2 = kc9Var.R;
        kdd kddVar = kc9Var.r;
        if (view == kddVar && kc9Var.N > 0.0f) {
            rectF2.set(0.0f, 0.0f, kddVar.getWidth(), kddVar.getHeight());
            kddVar.getMatrix().mapRect(rectF2);
            rectF2.offset(kddVar.getLeft(), kddVar.getTop());
            rectF2.inset(-cn.M(4.0f), -cn.M(4.0f));
            float M = cn.M(28.0f);
            if (rectF2.top < kc9Var.N + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, kc9Var.N));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, z63Var.s(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = kc9Var.N;
                rectF.set(f, f2, rectF2.right, M + f2);
                z63Var.l(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        kc9 kc9Var = this.a;
        TextView textView = kc9Var.x;
        s79 s79Var = kc9Var.w;
        kdd kddVar = kc9Var.r;
        getLocationOnScreen(kc9Var.Z);
        int i5 = kc9Var.L.a;
        int width = getWidth();
        x26 x26Var = kc9Var.L;
        int h = k09.h(width - x26Var.a, x26Var.c, 2, i5);
        int height = ((getHeight() - kc9Var.L.d) - cn.M(16.0f)) - (kc9Var.c() ? s79Var.getMeasuredHeight() : 0);
        s79Var.layout(h - (s79Var.getMeasuredWidth() / 2), height, ((s79Var.getMeasuredWidth() + 1) / 2) + h, s79Var.getMeasuredHeight() + height);
        int M = cn.M(36.0f) + Math.max(kc9Var.L.b, cn.m);
        textView.layout(h - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + h, textView.getMeasuredHeight() + M);
        kc9Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + cn.M(12.0f) : 0) + cn.M(24.0f) + Math.max(kc9Var.L.b, cn.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - cn.M(24.0f)) - kddVar.getMeasuredHeight()), (getHeight() - kddVar.getMeasuredHeight()) / 2));
        int measuredWidth = h - (kddVar.getMeasuredWidth() / 2);
        kddVar.layout(measuredWidth, max, kddVar.getMeasuredWidth() + measuredWidth, kddVar.getMeasuredHeight() + max);
        kc9Var.s.layout(0, 0, getWidth(), getHeight());
        kc9Var.n.layout(0, 0, getWidth(), getHeight());
        un0.d(kc9Var.I, this);
        kc9Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        kc9 kc9Var = this.a;
        kdd kddVar = kc9Var.r;
        x26 x26Var = kc9Var.L;
        int max = Math.max(1, (size - x26Var.a) - x26Var.c);
        kc9Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - cn.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(60.0f), TLObject.FLAG_30));
        TextView textView = kc9Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - cn.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(cn.M(420.0f), Math.max(1, max - cn.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(kc9Var.L.b, cn.m)) - kc9Var.L.d) - cn.M(kc9Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + cn.M(12.0f) : 0));
        kddVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (kddVar.getMeasuredHeight() > max2) {
            int paddingRight = kddVar.getPaddingRight() + kddVar.getPaddingLeft();
            int paddingBottom = kddVar.getPaddingBottom() + kddVar.getPaddingTop();
            kddVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, kddVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        kc9Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        kc9Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
