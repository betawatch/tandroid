// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ha6 extends LinearLayout {
    public m2b a;
    Path b;
    public final /* synthetic */ la6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha6(la6 la6Var, Context context) {
        super(context);
        this.c = la6Var;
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
            m2b m2bVar = this.a;
            if (m2bVar == null) {
                m2bVar = new m2b(1, ep7.Y3);
                this.a = m2bVar;
            }
            m2bVar.f(0, 0, getWidth(), getHeight());
            m2b m2bVar2 = this.a;
            m2bVar2.h = 30.0f;
            m2bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
