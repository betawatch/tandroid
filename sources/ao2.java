// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ao2 extends ScrollView {
    public final /* synthetic */ LinearLayout a;
    public final /* synthetic */ jo2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao2(jo2 jo2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = jo2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + ol.M(1.0f);
        int M = ol.M(36.0f);
        RectF rectF = ol.P;
        rectF.set((getMeasuredWidth() - M) / 2.0f, y, (getMeasuredWidth() + M) / 2.0f, ol.M(4.0f) + y);
        wtb.s0.setColor(-10790053);
        canvas.drawRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), wtb.s0);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.h1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - ol.M(24.0f)) * 0.8333333f) + ol.M(88.0f));
    }
}
