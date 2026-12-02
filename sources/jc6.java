// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class jc6 extends LinearLayout {
    public x4b a;
    Path b;
    public final /* synthetic */ nc6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc6(nc6 nc6Var, Context context) {
        super(context);
        this.c = nc6Var;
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
            x4b x4bVar = this.a;
            if (x4bVar == null) {
                x4bVar = new x4b(1, or7.Y3);
                this.a = x4bVar;
            }
            x4bVar.f(0, 0, getWidth(), getHeight());
            x4b x4bVar2 = this.a;
            x4bVar2.h = 30.0f;
            x4bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
