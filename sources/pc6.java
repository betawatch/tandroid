// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class pc6 extends LinearLayout {
    public y2b a;
    Path b;
    public final /* synthetic */ tc6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc6(tc6 tc6Var, Context context) {
        super(context);
        this.c = tc6Var;
        this.b = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, pm.M(13.0f), pm.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            y2b y2bVar = this.a;
            if (y2bVar == null) {
                y2bVar = new y2b(1, ws7.Y3);
                this.a = y2bVar;
            }
            y2bVar.f(0, 0, getWidth(), getHeight());
            y2b y2bVar2 = this.a;
            y2bVar2.h = 30.0f;
            y2bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
