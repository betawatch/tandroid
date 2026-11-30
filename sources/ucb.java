// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ucb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ vcb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ucb(vcb vcbVar, Activity activity) {
        super(activity);
        this.e = vcbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        vcb vcbVar = this.e;
        FrameLayout frameLayout = i <= -1 ? vcbVar.b : i >= 1 ? vcbVar.f : vcbVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - hl.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vcb vcbVar = this.e;
        int floor = (int) Math.floor(vcbVar.r);
        RectF rectF = this.a;
        a(rectF, floor);
        int ceil = (int) Math.ceil(vcbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = vcbVar.r;
        float floor2 = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        hl.W1(floor2, rectF, rectF2, rectF3);
        int p1 = xrb.p1(0.15f, fn2.f(vcbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
