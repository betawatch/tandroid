// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class c61 extends FrameLayout {
    public int a;
    public final Rect b;
    public final hn c;
    public final /* synthetic */ g61 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c61(g61 g61Var, Context context) {
        super(context);
        this.d = g61Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new hn(220L, this, i83.h);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        g61 g61Var = this.d;
        float e = this.c.e(false, g61Var.n.getWidth()) / 2.0f;
        int scaleX = (int) (width - (g61Var.n.getScaleX() * e));
        int scaleY = (int) (((1.0f - g61Var.n.getScaleY()) * g61Var.n.getHeight()) + g61Var.n.getY());
        int scaleX2 = (int) ((g61Var.n.getScaleX() * e) + width);
        int y = (int) (g61Var.n.getY() + g61Var.n.getHeight());
        Rect rect = this.b;
        rect.set(scaleX, scaleY, scaleX2, y);
        g61Var.r.setBounds(rect);
        g61Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        g61 g61Var = this.d;
        g61Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, cm.M(36.0f) + g61Var.n.getMeasuredHeight()), TLObject.FLAG_30));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
