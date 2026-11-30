// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gb0 extends FrameLayout {
    private Path a;
    public final Paint b;
    public final /* synthetic */ ob0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb0(ob0 ob0Var, Activity activity) {
        super(activity);
        this.c = ob0Var;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Paint paint = this.b;
        xrb.m(paint);
        paint.setColor(xrb.v0(xrb.G8, this.c.getResourceProvider()));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        RectF rectF = hl.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        this.a.rewind();
        this.a.addRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        super.dispatchDraw(canvas);
    }
}
