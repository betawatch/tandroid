// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class na6 extends LinearLayout {
    public zxa a;
    Path b;
    public final /* synthetic */ ra6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na6(ra6 ra6Var, Context context) {
        super(context);
        this.c = ra6Var;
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
            zxa zxaVar = this.a;
            if (zxaVar == null) {
                zxaVar = new zxa(1, jq7.Y3);
                this.a = zxaVar;
            }
            zxaVar.f(0, 0, getWidth(), getHeight());
            zxa zxaVar2 = this.a;
            zxaVar2.h = 30.0f;
            zxaVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
