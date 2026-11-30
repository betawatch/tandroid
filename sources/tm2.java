// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tm2 extends ScrollView {
    public final /* synthetic */ LinearLayout a;
    public final /* synthetic */ cn2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm2(cn2 cn2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = cn2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + hl.M(1.0f);
        int M = hl.M(36.0f);
        RectF rectF = hl.P;
        rectF.set((getMeasuredWidth() - M) / 2.0f, y, (getMeasuredWidth() + M) / 2.0f, hl.M(4.0f) + y);
        xrb.s0.setColor(-10790053);
        canvas.drawRoundRect(rectF, hl.M(2.0f), hl.M(2.0f), xrb.s0);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.l1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - hl.M(24.0f)) * 0.8333333f) + hl.M(88.0f));
    }
}
