// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class b51 extends FrameLayout {
    public int a;
    public final Rect b;
    public final um c;
    public final /* synthetic */ f51 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b51(f51 f51Var, Context context) {
        super(context);
        this.d = f51Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new um(220L, this, j63.h);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        f51 f51Var = this.d;
        float e = this.c.e(false, f51Var.n.getWidth()) / 2.0f;
        int scaleX = (int) (width - (f51Var.n.getScaleX() * e));
        int scaleY = (int) (((1.0f - f51Var.n.getScaleY()) * f51Var.n.getHeight()) + f51Var.n.getY());
        int scaleX2 = (int) ((f51Var.n.getScaleX() * e) + width);
        int y = (int) (f51Var.n.getY() + f51Var.n.getHeight());
        Rect rect = this.b;
        rect.set(scaleX, scaleY, scaleX2, y);
        f51Var.r.setBounds(rect);
        f51Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        f51 f51Var = this.d;
        f51Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, pl.M(36.0f) + f51Var.n.getMeasuredHeight()), TLObject.FLAG_30));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
