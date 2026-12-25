// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ar2 extends ScrollView {
    public final /* synthetic */ LinearLayout a;
    public final /* synthetic */ kr2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar2(kr2 kr2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = kr2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + cn.M(1.0f);
        int M = cn.M(36.0f);
        RectF rectF = cn.P;
        rectF.set((getMeasuredWidth() - M) / 2.0f, y, (getMeasuredWidth() + M) / 2.0f, cn.M(4.0f) + y);
        d7c.q0.setColor(-10790053);
        canvas.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), d7c.q0);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.k1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - cn.M(24.0f)) * 0.8333333f) + cn.M(88.0f));
    }
}
