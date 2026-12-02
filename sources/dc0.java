// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class dc0 extends FrameLayout {
    private Path a;
    public final Paint b;
    public final /* synthetic */ lc0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc0(lc0 lc0Var, Activity activity) {
        super(activity);
        this.c = lc0Var;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Paint paint = this.b;
        xtb.m(paint);
        paint.setColor(xtb.v0(xtb.G8, this.c.getResourceProvider()));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        RectF rectF = ol.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        this.a.rewind();
        this.a.addRoundRect(rectF, ol.M(12.0f), ol.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        super.dispatchDraw(canvas);
    }
}
