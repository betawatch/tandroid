// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class o41 extends FrameLayout {
    public int a;
    public final Rect b;
    public final lm c;
    public final /* synthetic */ s41 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o41(s41 s41Var, Context context) {
        super(context);
        this.d = s41Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new lm(220L, this, q53.h);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        s41 s41Var = this.d;
        float e = this.c.e(false, s41Var.n.getWidth()) / 2.0f;
        int scaleX = (int) (width - (s41Var.n.getScaleX() * e));
        int scaleY = (int) (((1.0f - s41Var.n.getScaleY()) * s41Var.n.getHeight()) + s41Var.n.getY());
        int scaleX2 = (int) ((s41Var.n.getScaleX() * e) + width);
        int y = (int) (s41Var.n.getY() + s41Var.n.getHeight());
        Rect rect = this.b;
        rect.set(scaleX, scaleY, scaleX2, y);
        s41Var.r.setBounds(rect);
        s41Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        s41 s41Var = this.d;
        s41Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, gl.M(36.0f) + s41Var.n.getMeasuredHeight()), TLObject.FLAG_30));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
