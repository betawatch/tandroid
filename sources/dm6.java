// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class dm6 extends LinearLayout {
    public iib a;
    Path b;
    public final /* synthetic */ hm6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dm6(hm6 hm6Var, Context context) {
        super(context);
        this.c = hm6Var;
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
            iib iibVar = this.a;
            if (iibVar == null) {
                iibVar = new iib(1, q28.Y3);
                this.a = iibVar;
            }
            iibVar.f(0, 0, getWidth(), getHeight());
            iib iibVar2 = this.a;
            iibVar2.h = 30.0f;
            iibVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
