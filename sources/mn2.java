// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mn2 extends ScrollView {
    public final /* synthetic */ LinearLayout a;
    public final /* synthetic */ vn2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mn2(vn2 vn2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = vn2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + gl.M(1.0f);
        int M = gl.M(36.0f);
        RectF rectF = gl.P;
        rectF.set((getMeasuredWidth() - M) / 2.0f, y, (getMeasuredWidth() + M) / 2.0f, gl.M(4.0f) + y);
        ctb.s0.setColor(-10790053);
        canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), ctb.s0);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.h1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - gl.M(24.0f)) * 0.8333333f) + gl.M(88.0f));
    }
}
