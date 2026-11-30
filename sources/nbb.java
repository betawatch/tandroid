// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class nbb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ obb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nbb(obb obbVar, Activity activity) {
        super(activity);
        this.e = obbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        obb obbVar = this.e;
        FrameLayout frameLayout = i <= -1 ? obbVar.b : i >= 1 ? obbVar.f : obbVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - gl.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        obb obbVar = this.e;
        int floor = (int) Math.floor(obbVar.r);
        RectF rectF = this.a;
        a(rectF, floor);
        int ceil = (int) Math.ceil(obbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = obbVar.r;
        float floor2 = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        gl.W1(floor2, rectF, rectF2, rectF3);
        int p1 = pqb.p1(0.15f, en2.f(obbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
