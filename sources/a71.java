// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a71 extends FrameLayout {
    public int a;
    public final Rect b;
    public final io c;
    public final /* synthetic */ e71 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a71(e71 e71Var, Context context) {
        super(context);
        this.d = e71Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new io(220L, this, k93.h);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        e71 e71Var = this.d;
        float f = this.c.f(false, e71Var.n.getWidth()) / 2.0f;
        int scaleX = (int) (width - (e71Var.n.getScaleX() * f));
        int scaleY = (int) (((1.0f - e71Var.n.getScaleY()) * e71Var.n.getHeight()) + e71Var.n.getY());
        int scaleX2 = (int) ((e71Var.n.getScaleX() * f) + width);
        int y = (int) (e71Var.n.getY() + e71Var.n.getHeight());
        Rect rect = this.b;
        rect.set(scaleX, scaleY, scaleX2, y);
        e71Var.r.setBounds(rect);
        e71Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        e71 e71Var = this.d;
        e71Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, cn.M(36.0f) + e71Var.n.getMeasuredHeight()), TLObject.FLAG_30));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
