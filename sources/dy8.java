// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dy8 extends vf2 {
    private final Path Ke;
    public final Paint Le;
    public final /* synthetic */ byte[] Me;
    public final /* synthetic */ int Ne;
    public final /* synthetic */ int Oe;
    public final /* synthetic */ fy8 Pe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy8(fy8 fy8Var, Context context, int i, bqd bqdVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, bqdVar);
        this.Pe = fy8Var;
        this.Me = bArr;
        this.Ne = i2;
        this.Oe = i3;
        this.Ke = new Path();
        this.Le = new Paint(1);
    }

    @Override // vf2
    public final void l1(Canvas canvas) {
        this.Y4 = 0;
        this.Z4 = this.W4.size() - 1;
        this.a5 = (-an.M(7.0f)) * this.Pe.H;
        super.l1(canvas);
    }

    @Override // vf2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int c2 = c2(this.Me);
        float b2 = b2(c2);
        float a2 = a2(c2);
        RectF rectF = an.P;
        rectF.set(getPollButtonsLeft(), b2, getPollButtonsRight(), a2);
        float f = rectF.top;
        float M = an.M(3.0f);
        fy8 fy8Var = this.Pe;
        rectF.top = an.V1(M, fy8Var.Z ? -an.M(3.0f) : 0.0f, fy8Var.H) + f;
        float f2 = rectF.bottom;
        boolean z = fy8Var.Z;
        float M2 = an.M(3.0f);
        if (!z) {
            M2 = an.V1(M2, 0.0f, fy8Var.H);
        }
        rectF.bottom = f2 + M2;
        this.Ke.rewind();
        this.Ke.addRoundRect(rectF, an.M(8.0f), an.M(8.0f), Path.Direction.CW);
        Paint paint = this.Le;
        paint.setColor(0);
        paint.setShadowLayer(an.M(2.0f), 0.0f, an.M(0.66f), fqd.q1(fy8Var.H * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, an.M(8.0f), an.M(8.0f), paint);
        canvas.clipPath(this.Ke);
        f1(canvas);
        canvas.restore();
    }

    @Override // vf2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Ne, this.Oe);
    }

    @Override // vf2, android.view.View
    public final void setPressed(boolean z) {
    }
}
