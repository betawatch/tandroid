// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class qa5 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ jc5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa5(jc5 jc5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.e = jc5Var;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jc5 jc5Var = this.e;
        ra5 ra5Var = jc5Var.u1;
        float y = ra5Var.getY() + ra5Var.getMeasuredHeight();
        z94 z94Var = jc5Var.m5;
        float f = y - z94Var.f;
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = this.a;
        rectF.set(0.0f, f, measuredWidth, measuredHeight);
        float y2 = ra5Var.getY() + ra5Var.getMeasuredHeight();
        float measuredWidth2 = getMeasuredWidth();
        float measuredHeight2 = getMeasuredHeight();
        RectF rectF2 = this.b;
        rectF2.set(0.0f, y2, measuredWidth2, measuredHeight2);
        float y3 = (ra5Var.getY() + ra5Var.getMeasuredHeight()) - z94Var.f;
        float measuredWidth3 = getMeasuredWidth();
        float y4 = ra5Var.getY() + ra5Var.getMeasuredHeight();
        RectF rectF3 = this.c;
        rectF3.set(0.0f, y3, measuredWidth3, y4);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.d;
        if (i < 29 || jc5Var.C4 == null || !canvas.isHardwareAccelerated()) {
            paint.setColor(-14933463);
            canvas.drawRect(rectF3, paint);
            paint.setColor(yn2.k(234881023, -14933463));
            canvas.drawRect(rectF2, paint);
        } else {
            paint.setColor(-14933463);
            canvas.drawRect(rectF, paint);
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(-getX(), -getY());
            float f2 = jc5Var.D4;
            canvas.scale(f2, f2);
            canvas.drawRenderNode(jc5Var.C4);
            canvas.restore();
            paint.setColor(234881023);
            canvas.drawRect(rectF2, paint);
        }
        super.dispatchDraw(canvas);
    }
}
