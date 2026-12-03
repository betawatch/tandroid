// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ceb extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final /* synthetic */ feb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ceb(feb febVar, Context context) {
        super(context);
        this.c = febVar;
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
        this.a.addRoundRect(rectF, pl.M(10.0f), pl.M(10.0f), Path.Direction.CW);
        deb debVar = this.c.f;
        if (debVar != null) {
            debVar.setMaxWidth(getMeasuredWidth() - pl.M(32.0f));
        }
    }
}
