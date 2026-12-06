// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ogb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ pgb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ogb(pgb pgbVar, Activity activity) {
        super(activity);
        this.e = pgbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        pgb pgbVar = this.e;
        FrameLayout frameLayout = i <= -1 ? pgbVar.b : i >= 1 ? pgbVar.f : pgbVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - ul.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        pgb pgbVar = this.e;
        int floor = (int) Math.floor(pgbVar.r);
        RectF rectF = this.a;
        a(rectF, floor);
        int ceil = (int) Math.ceil(pgbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = pgbVar.r;
        float floor2 = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        ul.X1(floor2, rectF, rectF2, rectF3);
        int r1 = svb.r1(0.15f, qo2.f(pgbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(r1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
