// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - am.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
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
        am.Y1(floor2, rectF, rectF2, rectF3);
        int r1 = jwb.r1(0.15f, vo2.f(fhbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(r1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
