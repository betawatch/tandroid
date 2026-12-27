// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class fm6 extends LinearLayout {
    public hjb a;
    Path b;
    public final /* synthetic */ jm6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm6(jm6 jm6Var, Context context) {
        super(context);
        this.c = jm6Var;
        this.b = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, an.M(13.0f), an.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            hjb hjbVar = this.a;
            if (hjbVar == null) {
                hjbVar = new hjb(1, e38.Y3);
                this.a = hjbVar;
            }
            hjbVar.f(0, 0, getWidth(), getHeight());
            hjb hjbVar2 = this.a;
            hjbVar2.h = 30.0f;
            hjbVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
