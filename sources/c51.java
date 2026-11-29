// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class c51 extends FrameLayout {
    public int a;
    public final Rect b;
    public final mn c;
    public final /* synthetic */ g51 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c51(g51 g51Var, Context context) {
        super(context);
        this.d = g51Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new mn(220L, this, r53.h);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        g51 g51Var = this.d;
        float e = this.c.e(false, g51Var.n.getWidth()) / 2.0f;
        int scaleX = (int) (width - (g51Var.n.getScaleX() * e));
        int scaleY = (int) (((1.0f - g51Var.n.getScaleY()) * g51Var.n.getHeight()) + g51Var.n.getY());
        int scaleX2 = (int) ((g51Var.n.getScaleX() * e) + width);
        int y = (int) (g51Var.n.getY() + g51Var.n.getHeight());
        Rect rect = this.b;
        rect.set(scaleX, scaleY, scaleX2, y);
        g51Var.r.setBounds(rect);
        g51Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        g51 g51Var = this.d;
        g51Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, hm.L(36.0f) + g51Var.n.getMeasuredHeight()), TLObject.FLAG_30));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
