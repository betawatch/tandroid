// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class i51 extends FrameLayout {
    public int a;
    public final Rect b;
    public final gn c;
    public final /* synthetic */ m51 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i51(m51 m51Var, Context context) {
        super(context);
        this.d = m51Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new gn(220L, this, a73.h);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        m51 m51Var = this.d;
        float f = this.c.f(false, m51Var.n.getWidth()) / 2.0f;
        int scaleX = (int) (width - (m51Var.n.getScaleX() * f));
        int scaleY = (int) (((1.0f - m51Var.n.getScaleY()) * m51Var.n.getHeight()) + m51Var.n.getY());
        int scaleX2 = (int) ((m51Var.n.getScaleX() * f) + width);
        int y = (int) (m51Var.n.getY() + m51Var.n.getHeight());
        Rect rect = this.b;
        rect.set(scaleX, scaleY, scaleX2, y);
        m51Var.r.setBounds(rect);
        m51Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        m51 m51Var = this.d;
        m51Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, bm.M(36.0f) + m51Var.n.getMeasuredHeight()), TLObject.FLAG_30));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
