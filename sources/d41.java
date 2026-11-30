// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d41 extends FrameLayout {
    public int a;
    public final Rect b;
    public final lm c;
    public final /* synthetic */ h41 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d41(h41 h41Var, Context context) {
        super(context);
        this.d = h41Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new lm(220L, this, t43.h);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        h41 h41Var = this.d;
        float e = this.c.e(false, h41Var.n.getWidth()) / 2.0f;
        int scaleX = (int) (width - (h41Var.n.getScaleX() * e));
        int scaleY = (int) (((1.0f - h41Var.n.getScaleY()) * h41Var.n.getHeight()) + h41Var.n.getY());
        int scaleX2 = (int) ((h41Var.n.getScaleX() * e) + width);
        int y = (int) (h41Var.n.getY() + h41Var.n.getHeight());
        Rect rect = this.b;
        rect.set(scaleX, scaleY, scaleX2, y);
        h41Var.r.setBounds(rect);
        h41Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        h41 h41Var = this.d;
        h41Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, gl.M(36.0f) + h41Var.n.getMeasuredHeight()), TLObject.FLAG_30));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
