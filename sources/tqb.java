// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class tqb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ uqb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tqb(uqb uqbVar, Activity activity) {
        super(activity);
        this.e = uqbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        uqb uqbVar = this.e;
        FrameLayout frameLayout = i <= -1 ? uqbVar.b : i >= 1 ? uqbVar.f : uqbVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - cm.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        uqb uqbVar = this.e;
        int floor = (int) Math.floor(uqbVar.r);
        RectF rectF = this.a;
        a(rectF, floor);
        int ceil = (int) Math.ceil(uqbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = uqbVar.r;
        float floor2 = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        cm.Y1(floor2, rectF, rectF2, rectF3);
        int p1 = j6c.p1(0.15f, lq2.f(uqbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
