// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class jm6 extends LinearLayout {
    public pib a;
    Path b;
    public final /* synthetic */ nm6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm6(nm6 nm6Var, Context context) {
        super(context);
        this.c = nm6Var;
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
            pib pibVar = this.a;
            if (pibVar == null) {
                pibVar = new pib(1, v28.Y3);
                this.a = pibVar;
            }
            pibVar.f(0, 0, getWidth(), getHeight());
            pib pibVar2 = this.a;
            pibVar2.h = 30.0f;
            pibVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
