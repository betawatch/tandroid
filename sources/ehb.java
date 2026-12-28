// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ehb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ fhb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ehb(fhb fhbVar, Activity activity) {
        super(activity);
        this.e = fhbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        fhb fhbVar = this.e;
        FrameLayout frameLayout = i <= -1 ? fhbVar.b : i >= 1 ? fhbVar.f : fhbVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - nm.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        fhb fhbVar = this.e;
        int floor = (int) Math.floor(fhbVar.r);
        RectF rectF = this.a;
        a(rectF, floor);
        int ceil = (int) Math.ceil(fhbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = fhbVar.r;
        float floor2 = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        nm.Z1(floor2, rectF, rectF2, rectF3);
        int q1 = aje.q1(0.15f, ro2.f(fhbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(q1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
