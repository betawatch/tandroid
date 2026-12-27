// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class qrb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ rrb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qrb(rrb rrbVar, Activity activity) {
        super(activity);
        this.e = rrbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        rrb rrbVar = this.e;
        FrameLayout frameLayout = i <= -1 ? rrbVar.b : i >= 1 ? rrbVar.f : rrbVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - an.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        rrb rrbVar = this.e;
        int floor = (int) Math.floor(rrbVar.r);
        RectF rectF = this.a;
        a(rectF, floor);
        int ceil = (int) Math.ceil(rrbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = rrbVar.r;
        float floor2 = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        an.Z1(floor2, rectF, rectF2, rectF3);
        int q1 = fqd.q1(0.15f, fr2.f(rrbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(q1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
