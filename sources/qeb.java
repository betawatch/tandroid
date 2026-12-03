// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class qeb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ reb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qeb(reb rebVar, Activity activity) {
        super(activity);
        this.e = rebVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        reb rebVar = this.e;
        FrameLayout frameLayout = i <= -1 ? rebVar.b : i >= 1 ? rebVar.f : rebVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - ol.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        reb rebVar = this.e;
        int floor = (int) Math.floor(rebVar.r);
        RectF rectF = this.a;
        a(rectF, floor);
        int ceil = (int) Math.ceil(rebVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = rebVar.r;
        float floor2 = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        ol.W1(floor2, rectF, rectF2, rectF3);
        int p1 = wtb.p1(0.15f, lo2.f(rebVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
