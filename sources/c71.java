// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c71 extends FrameLayout {
    public int a;
    public final Rect b;
    public final io c;
    public final /* synthetic */ g71 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c71(g71 g71Var, Context context) {
        super(context);
        this.d = g71Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new io(220L, this, m93.h);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        g71 g71Var = this.d;
        float f = this.c.f(false, g71Var.n.getWidth()) / 2.0f;
        int scaleX = (int) (width - (g71Var.n.getScaleX() * f));
        int scaleY = (int) (((1.0f - g71Var.n.getScaleY()) * g71Var.n.getHeight()) + g71Var.n.getY());
        int scaleX2 = (int) ((g71Var.n.getScaleX() * f) + width);
        int y = (int) (g71Var.n.getY() + g71Var.n.getHeight());
        Rect rect = this.b;
        rect.set(scaleX, scaleY, scaleX2, y);
        g71Var.r.setBounds(rect);
        g71Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        g71 g71Var = this.d;
        g71Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, cn.M(36.0f) + g71Var.n.getMeasuredHeight()), TLObject.FLAG_30));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
