// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class fgb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ ggb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fgb(ggb ggbVar, Activity activity) {
        super(activity);
        this.e = ggbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        ggb ggbVar = this.e;
        FrameLayout frameLayout = i <= -1 ? ggbVar.b : i >= 1 ? ggbVar.f : ggbVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - pl.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ggb ggbVar = this.e;
        int floor = (int) Math.floor(ggbVar.r);
        RectF rectF = this.a;
        a(rectF, floor);
        int ceil = (int) Math.ceil(ggbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = ggbVar.r;
        float floor2 = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        pl.X1(floor2, rectF, rectF2, rectF3);
        int p1 = lvb.p1(0.15f, mo2.f(ggbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
