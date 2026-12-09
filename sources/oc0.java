// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class oc0 extends FrameLayout {
    private Path a;
    public final Paint b;
    public final /* synthetic */ wc0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc0(wc0 wc0Var, Activity activity) {
        super(activity);
        this.c = wc0Var;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Paint paint = this.b;
        nwb.m(paint);
        paint.setColor(nwb.w0(nwb.G8, this.c.getResourceProvider()));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        this.a.rewind();
        this.a.addRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        super.dispatchDraw(canvas);
    }
}
