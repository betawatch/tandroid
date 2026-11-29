// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fbb extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final /* synthetic */ ibb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fbb(ibb ibbVar, Context context) {
        super(context);
        this.c = ibbVar;
        this.a = new Path();
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.a);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.rewind();
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        this.a.addRoundRect(rectF, hm.L(10.0f), hm.L(10.0f), Path.Direction.CW);
        gbb gbbVar = this.c.f;
        if (gbbVar != null) {
            gbbVar.setMaxWidth(getMeasuredWidth() - hm.L(32.0f));
        }
    }
}
