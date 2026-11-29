// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ubb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ vbb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ubb(vbb vbbVar, Activity activity) {
        super(activity);
        this.e = vbbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        vbb vbbVar = this.e;
        FrameLayout frameLayout = i <= -1 ? vbbVar.b : i >= 1 ? vbbVar.f : vbbVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - hm.L(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vbb vbbVar = this.e;
        int floor = (int) Math.floor(vbbVar.r);
        RectF rectF = this.a;
        a(rectF, floor);
        int ceil = (int) Math.ceil(vbbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = vbbVar.r;
        float floor2 = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        hm.X1(rectF, rectF2, floor2, rectF3);
        int p1 = brb.p1(0.15f, co2.f(vbbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
