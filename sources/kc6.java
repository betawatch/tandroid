// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kc6 extends LinearLayout {
    public w4b a;
    Path b;
    public final /* synthetic */ oc6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc6(oc6 oc6Var, Context context) {
        super(context);
        this.c = oc6Var;
        this.b = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, gl.M(13.0f), gl.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            w4b w4bVar = this.a;
            if (w4bVar == null) {
                w4bVar = new w4b(1, nr7.Y3);
                this.a = w4bVar;
            }
            w4bVar.f(0, 0, getWidth(), getHeight());
            w4b w4bVar2 = this.a;
            w4bVar2.h = 30.0f;
            w4bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
