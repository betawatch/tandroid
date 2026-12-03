// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class reb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ seb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public reb(seb sebVar, Activity activity) {
        super(activity);
        this.e = sebVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        seb sebVar = this.e;
        FrameLayout frameLayout = i <= -1 ? sebVar.b : i >= 1 ? sebVar.f : sebVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - pl.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        seb sebVar = this.e;
        int floor = (int) Math.floor(sebVar.r);
        RectF rectF = this.a;
        a(rectF, floor);
        int ceil = (int) Math.ceil(sebVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = sebVar.r;
        float floor2 = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        pl.X1(floor2, rectF, rectF2, rectF3);
        int p1 = wtb.p1(0.15f, mo2.f(sebVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
