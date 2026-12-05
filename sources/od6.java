// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class od6 extends LinearLayout {
    public e7b a;
    Path b;
    public final /* synthetic */ td6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od6(td6 td6Var, Context context) {
        super(context);
        this.c = td6Var;
        this.b = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = pl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, pl.M(13.0f), pl.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            e7b e7bVar = this.a;
            if (e7bVar == null) {
                e7bVar = new e7b(1, rt7.Y3);
                this.a = e7bVar;
            }
            e7bVar.f(0, 0, getWidth(), getHeight());
            e7b e7bVar2 = this.a;
            e7bVar2.h = 30.0f;
            e7bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
