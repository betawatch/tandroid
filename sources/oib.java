// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class oib extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final /* synthetic */ rib c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oib(rib ribVar, Context context) {
        super(context);
        this.c = ribVar;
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
        this.a.addRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), Path.Direction.CW);
        pib pibVar = this.c.f;
        if (pibVar != null) {
            pibVar.setMaxWidth(getMeasuredWidth() - bm.M(32.0f));
        }
    }
}
