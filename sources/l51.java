// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class l51 extends FrameLayout {
    public int a;
    public final Rect b;
    public final gn c;
    public final /* synthetic */ p51 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l51(p51 p51Var, Context context) {
        super(context);
        this.d = p51Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new gn(220L, this, f73.h);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        p51 p51Var = this.d;
        float e = this.c.e(false, p51Var.n.getWidth()) / 2.0f;
        int scaleX = (int) (width - (p51Var.n.getScaleX() * e));
        int scaleY = (int) (((1.0f - p51Var.n.getScaleY()) * p51Var.n.getHeight()) + p51Var.n.getY());
        int scaleX2 = (int) ((p51Var.n.getScaleX() * e) + width);
        int y = (int) (p51Var.n.getY() + p51Var.n.getHeight());
        Rect rect = this.b;
        rect.set(scaleX, scaleY, scaleX2, y);
        p51Var.r.setBounds(rect);
        p51Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        p51 p51Var = this.d;
        p51Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, bm.M(36.0f) + p51Var.n.getMeasuredHeight()), TLObject.FLAG_30));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
