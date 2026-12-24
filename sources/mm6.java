// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class mm6 extends LinearLayout {
    public ojb a;
    Path b;
    public final /* synthetic */ qm6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm6(qm6 qm6Var, Context context) {
        super(context);
        this.c = qm6Var;
        this.b = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, cn.M(13.0f), cn.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            ojb ojbVar = this.a;
            if (ojbVar == null) {
                ojbVar = new ojb(1, j38.Y3);
                this.a = ojbVar;
            }
            ojbVar.f(0, 0, getWidth(), getHeight());
            ojb ojbVar2 = this.a;
            ojbVar2.h = 30.0f;
            ojbVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
