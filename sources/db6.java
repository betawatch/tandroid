// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class db6 extends LinearLayout {
    public s2b a;
    Path b;
    public final /* synthetic */ hb6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db6(hb6 hb6Var, Context context) {
        super(context);
        this.c = hb6Var;
        this.b = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = hm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, hm.L(13.0f), hm.L(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            s2b s2bVar = this.a;
            if (s2bVar == null) {
                s2bVar = new s2b(1, op7.Y3);
                this.a = s2bVar;
            }
            s2bVar.f(0, 0, getWidth(), getHeight());
            s2b s2bVar2 = this.a;
            s2bVar2.h = 30.0f;
            s2bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
