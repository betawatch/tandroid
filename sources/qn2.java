// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qn2 extends ScrollView {
    public final /* synthetic */ LinearLayout a;
    public final /* synthetic */ zn2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn2(zn2 zn2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = zn2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + hm.L(1.0f);
        int L = hm.L(36.0f);
        RectF rectF = hm.P;
        rectF.set((getMeasuredWidth() - L) / 2.0f, y, (getMeasuredWidth() + L) / 2.0f, hm.L(4.0f) + y);
        brb.s0.setColor(-10790053);
        canvas.drawRoundRect(rectF, hm.L(2.0f), hm.L(2.0f), brb.s0);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.l1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - hm.L(24.0f)) * 0.8333333f) + hm.L(88.0f));
    }
}
