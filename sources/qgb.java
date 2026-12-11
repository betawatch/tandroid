// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qgb extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final /* synthetic */ tgb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qgb(tgb tgbVar, Context context) {
        super(context);
        this.c = tgbVar;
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
        this.a.addRoundRect(rectF, am.M(10.0f), am.M(10.0f), Path.Direction.CW);
        rgb rgbVar = this.c.f;
        if (rgbVar != null) {
            rgbVar.setMaxWidth(getMeasuredWidth() - am.M(32.0f));
        }
    }
}
