// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        xtb.s0.setColor(-10790053);
        canvas.drawRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), xtb.s0);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.h1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - ol.M(24.0f)) * 0.8333333f) + ol.M(88.0f));
    }
}
