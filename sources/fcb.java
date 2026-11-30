// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fcb extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final /* synthetic */ icb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fcb(icb icbVar, Context context) {
        super(context);
        this.c = icbVar;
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
        this.a.addRoundRect(rectF, hl.M(10.0f), hl.M(10.0f), Path.Direction.CW);
        gcb gcbVar = this.c.f;
        if (gcbVar != null) {
            gcbVar.setMaxWidth(getMeasuredWidth() - hl.M(32.0f));
        }
    }
}
