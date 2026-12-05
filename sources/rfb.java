// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rfb extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final /* synthetic */ ufb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rfb(ufb ufbVar, Context context) {
        super(context);
        this.c = ufbVar;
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
        sfb sfbVar = this.c.f;
        if (sfbVar != null) {
            sfbVar.setMaxWidth(getMeasuredWidth() - pl.M(32.0f));
        }
    }
}
