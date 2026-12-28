// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fo2 extends ScrollView {
    public final /* synthetic */ LinearLayout a;
    public final /* synthetic */ po2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo2(po2 po2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = po2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + nm.M(1.0f);
        int M = nm.M(36.0f);
        RectF rectF = nm.P;
        rectF.set((getMeasuredWidth() - M) / 2.0f, y, (getMeasuredWidth() + M) / 2.0f, nm.M(4.0f) + y);
        aje.q0.setColor(-10790053);
        canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), aje.q0);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.k1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - nm.M(24.0f)) * 0.8333333f) + nm.M(88.0f));
    }
}
