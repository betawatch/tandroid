// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hsb extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final /* synthetic */ ksb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hsb(ksb ksbVar, Context context) {
        super(context);
        this.c = ksbVar;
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
        this.a.addRoundRect(rectF, cn.M(10.0f), cn.M(10.0f), Path.Direction.CW);
        isb isbVar = this.c.f;
        if (isbVar != null) {
            isbVar.setMaxWidth(getMeasuredWidth() - cn.M(32.0f));
        }
    }
}
