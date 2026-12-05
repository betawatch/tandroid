// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ao2 extends ScrollView {
    public final /* synthetic */ LinearLayout a;
    public final /* synthetic */ ko2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao2(ko2 ko2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = ko2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + pl.M(1.0f);
        int M = pl.M(36.0f);
        RectF rectF = pl.P;
        rectF.set((getMeasuredWidth() - M) / 2.0f, y, (getMeasuredWidth() + M) / 2.0f, pl.M(4.0f) + y);
        lvb.s0.setColor(-10790053);
        canvas.drawRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), lvb.s0);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.h1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - pl.M(24.0f)) * 0.8333333f) + pl.M(88.0f));
    }
}
