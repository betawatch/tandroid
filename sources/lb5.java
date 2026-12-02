// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class lb5 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ ed5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb5(ed5 ed5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.e = ed5Var;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ed5 ed5Var = this.e;
        mb5 mb5Var = ed5Var.u1;
        float y = mb5Var.getY() + mb5Var.getMeasuredHeight();
        ua4 ua4Var = ed5Var.m5;
        float f = y - ua4Var.f;
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = this.a;
        rectF.set(0.0f, f, measuredWidth, measuredHeight);
        float y2 = mb5Var.getY() + mb5Var.getMeasuredHeight();
        float measuredWidth2 = getMeasuredWidth();
        float measuredHeight2 = getMeasuredHeight();
        RectF rectF2 = this.b;
        rectF2.set(0.0f, y2, measuredWidth2, measuredHeight2);
        float y3 = (mb5Var.getY() + mb5Var.getMeasuredHeight()) - ua4Var.f;
        float measuredWidth3 = getMeasuredWidth();
        float y4 = mb5Var.getY() + mb5Var.getMeasuredHeight();
        RectF rectF3 = this.c;
        rectF3.set(0.0f, y3, measuredWidth3, y4);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.d;
        if (i < 29 || ed5Var.C4 == null || !canvas.isHardwareAccelerated()) {
            paint.setColor(-14933463);
            canvas.drawRect(rectF3, paint);
            paint.setColor(lo2.k(234881023, -14933463));
            canvas.drawRect(rectF2, paint);
        } else {
            paint.setColor(-14933463);
            canvas.drawRect(rectF, paint);
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(-getX(), -getY());
            float f2 = ed5Var.D4;
            canvas.scale(f2, f2);
            canvas.drawRenderNode(ed5Var.C4);
            canvas.restore();
            paint.setColor(234881023);
            canvas.drawRect(rectF2, paint);
        }
        super.dispatchDraw(canvas);
    }
}
