// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bsb extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final /* synthetic */ esb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bsb(esb esbVar, Context context) {
        super(context);
        this.c = esbVar;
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
        this.a.addRoundRect(rectF, an.M(10.0f), an.M(10.0f), Path.Direction.CW);
        csb csbVar = this.c.f;
        if (csbVar != null) {
            csbVar.setMaxWidth(getMeasuredWidth() - an.M(32.0f));
        }
    }
}
