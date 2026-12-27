// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class psb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ qsb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public psb(qsb qsbVar, Activity activity) {
        super(activity);
        this.e = qsbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        qsb qsbVar = this.e;
        FrameLayout frameLayout = i <= -1 ? qsbVar.b : i >= 1 ? qsbVar.f : qsbVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - an.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qsb qsbVar = this.e;
        int floor = (int) Math.floor(qsbVar.r);
        RectF rectF = this.a;
        a(rectF, floor);
        int ceil = (int) Math.ceil(qsbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = qsbVar.r;
        float floor2 = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        an.Z1(floor2, rectF, rectF2, rectF3);
        int q1 = ord.q1(0.15f, gr2.f(qsbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(q1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
