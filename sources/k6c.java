// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class k6c extends yd2 {
    public final Paint Ae;
    public final /* synthetic */ int Be;
    public final /* synthetic */ int Ce;
    public final /* synthetic */ int De;
    public final /* synthetic */ m6c Ee;
    private final Path ze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6c(m6c m6cVar, Context context, int i, k0c k0cVar, int i2, int i3, int i4) {
        super(context, i, false, null, k0cVar);
        this.Ee = m6cVar;
        this.Be = i2;
        this.Ce = i3;
        this.De = i4;
        this.ze = new Path();
        this.Ae = new Paint(1);
    }

    @Override // yd2
    public final void j1(Canvas canvas) {
        this.V4 = 0;
        this.W4 = this.T4.size() - 1;
        super.j1(canvas);
    }

    @Override // yd2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int i2 = i2(this.Be);
        float a2 = a2(i2);
        float Z1 = Z1(i2);
        RectF rectF = bm.P;
        rectF.set(getPollButtonsLeft(), a2, getPollButtonsRight(), Z1);
        this.ze.rewind();
        this.ze.addRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
        Paint paint = this.Ae;
        paint.setColor(0);
        paint.setShadowLayer(bm.M(2.0f), 0.0f, bm.M(0.66f), p0c.p1(this.Ee.y * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), paint);
        canvas.clipPath(this.ze);
        d1(canvas);
        canvas.restore();
    }

    @Override // yd2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Ce, this.De);
    }

    @Override // yd2, android.view.View
    public final void setPressed(boolean z) {
    }
}
