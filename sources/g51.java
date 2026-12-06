// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g51 extends FrameLayout {
    public int a;
    public final Rect b;
    public final zm c;
    public final /* synthetic */ k51 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g51(k51 k51Var, Context context) {
        super(context);
        this.d = k51Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new zm(220L, this, n63.h);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        k51 k51Var = this.d;
        float e = this.c.e(false, k51Var.n.getWidth()) / 2.0f;
        int scaleX = (int) (width - (k51Var.n.getScaleX() * e));
        int scaleY = (int) (((1.0f - k51Var.n.getScaleY()) * k51Var.n.getHeight()) + k51Var.n.getY());
        int scaleX2 = (int) ((k51Var.n.getScaleX() * e) + width);
        int y = (int) (k51Var.n.getY() + k51Var.n.getHeight());
        Rect rect = this.b;
        rect.set(scaleX, scaleY, scaleX2, y);
        k51Var.r.setBounds(rect);
        k51Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        k51 k51Var = this.d;
        k51Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, ul.M(36.0f) + k51Var.n.getMeasuredHeight()), TLObject.FLAG_30));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
