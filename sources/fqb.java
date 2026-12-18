// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fqb extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final /* synthetic */ iqb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fqb(iqb iqbVar, Context context) {
        super(context);
        this.c = iqbVar;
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
        this.a.addRoundRect(rectF, cm.M(10.0f), cm.M(10.0f), Path.Direction.CW);
        gqb gqbVar = this.c.f;
        if (gqbVar != null) {
            gqbVar.setMaxWidth(getMeasuredWidth() - cm.M(32.0f));
        }
    }
}
