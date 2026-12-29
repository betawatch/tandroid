// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ajb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ bjb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajb(bjb bjbVar, Activity activity) {
        super(activity);
        this.e = bjbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        bjb bjbVar = this.e;
        FrameLayout frameLayout = i <= -1 ? bjbVar.b : i >= 1 ? bjbVar.f : bjbVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - nm.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        bjb bjbVar = this.e;
        int floor = (int) Math.floor(bjbVar.r);
        RectF rectF = this.a;
        a(rectF, floor);
        int ceil = (int) Math.ceil(bjbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = bjbVar.r;
        float floor2 = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        nm.Z1(floor2, rectF, rectF2, rectF3);
        int q1 = yle.q1(0.15f, so2.f(bjbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(q1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
