// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class us8 extends yd2 {
    public final Paint Ae;
    public final /* synthetic */ byte[] Be;
    public final /* synthetic */ int Ce;
    public final /* synthetic */ int De;
    public final /* synthetic */ ws8 Ee;
    private final Path ze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us8(ws8 ws8Var, Context context, int i, k0c k0cVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, k0cVar);
        this.Ee = ws8Var;
        this.Be = bArr;
        this.Ce = i2;
        this.De = i3;
        this.ze = new Path();
        this.Ae = new Paint(1);
    }

    @Override // yd2
    public final void j1(Canvas canvas) {
        this.V4 = 0;
        this.W4 = this.T4.size() - 1;
        this.X4 = (-bm.M(7.0f)) * this.Ee.E;
        super.j1(canvas);
    }

    @Override // yd2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int b2 = b2(this.Be);
        float a2 = a2(b2);
        float Z1 = Z1(b2);
        RectF rectF = bm.P;
        rectF.set(getPollButtonsLeft(), a2, getPollButtonsRight(), Z1);
        float f = rectF.top;
        float M = bm.M(3.0f);
        ws8 ws8Var = this.Ee;
        rectF.top = bm.V1(M, ws8Var.W ? -bm.M(3.0f) : 0.0f, ws8Var.E) + f;
        float f2 = rectF.bottom;
        boolean z = ws8Var.W;
        float M2 = bm.M(3.0f);
        if (!z) {
            M2 = bm.V1(M2, 0.0f, ws8Var.E);
        }
        rectF.bottom = f2 + M2;
        this.ze.rewind();
        this.ze.addRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
        Paint paint = this.Ae;
        paint.setColor(0);
        paint.setShadowLayer(bm.M(2.0f), 0.0f, bm.M(0.66f), p0c.p1(ws8Var.E * 0.2f, -16777216));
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
