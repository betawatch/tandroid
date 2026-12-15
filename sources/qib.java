// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class qib extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ rib e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qib(rib ribVar, Activity activity) {
        super(activity);
        this.e = ribVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        rib ribVar = this.e;
        FrameLayout frameLayout = i <= -1 ? ribVar.b : i >= 1 ? ribVar.f : ribVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - bm.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        rib ribVar = this.e;
        int floor = (int) Math.floor(ribVar.r);
        RectF rectF = this.a;
        a(rectF, floor);
        int ceil = (int) Math.ceil(ribVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = ribVar.r;
        float floor2 = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        bm.Y1(floor2, rectF, rectF2, rectF3);
        int p1 = vxb.p1(0.15f, hp2.f(ribVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
