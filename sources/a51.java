// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class a51 extends FrameLayout {
    public int a;
    public final Rect b;
    public final tm c;
    public final /* synthetic */ e51 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a51(e51 e51Var, Context context) {
        super(context);
        this.d = e51Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new tm(220L, this, j63.h);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        e51 e51Var = this.d;
        float e = this.c.e(false, e51Var.n.getWidth()) / 2.0f;
        int scaleX = (int) (width - (e51Var.n.getScaleX() * e));
        int scaleY = (int) (((1.0f - e51Var.n.getScaleY()) * e51Var.n.getHeight()) + e51Var.n.getY());
        int scaleX2 = (int) ((e51Var.n.getScaleX() * e) + width);
        int y = (int) (e51Var.n.getY() + e51Var.n.getHeight());
        Rect rect = this.b;
        rect.set(scaleX, scaleY, scaleX2, y);
        e51Var.r.setBounds(rect);
        e51Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        e51 e51Var = this.d;
        e51Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, ol.M(36.0f) + e51Var.n.getMeasuredHeight()), TLObject.FLAG_30));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
