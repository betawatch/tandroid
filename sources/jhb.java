// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class jhb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ khb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jhb(khb khbVar, Activity activity) {
        super(activity);
        this.e = khbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        khb khbVar = this.e;
        FrameLayout frameLayout = i <= -1 ? khbVar.b : i >= 1 ? khbVar.f : khbVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - bm.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        khb khbVar = this.e;
        int floor = (int) Math.floor(khbVar.r);
        RectF rectF = this.a;
        a(rectF, floor);
        int ceil = (int) Math.ceil(khbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = khbVar.r;
        float floor2 = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        bm.Y1(floor2, rectF, rectF2, rectF3);
        int r1 = nwb.r1(0.15f, vo2.f(khbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(r1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
