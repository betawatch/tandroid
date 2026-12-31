// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sm2 extends ScrollView {
    public final /* synthetic */ LinearLayout a;
    public final /* synthetic */ cn2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm2(cn2 cn2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = cn2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + pm.M(1.0f);
        int M = pm.M(36.0f);
        RectF rectF = pm.P;
        rectF.set((getMeasuredWidth() - M) / 2.0f, y, (getMeasuredWidth() + M) / 2.0f, pm.M(4.0f) + y);
        ave.q0.setColor(-10790053);
        canvas.drawRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), ave.q0);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.k1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - pm.M(24.0f)) * 0.8333333f) + pm.M(88.0f));
    }
}
