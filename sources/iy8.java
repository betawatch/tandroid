// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class iy8 extends dg2 {
    private final Path Ke;
    public final Paint Le;
    public final /* synthetic */ byte[] Me;
    public final /* synthetic */ int Ne;
    public final /* synthetic */ int Oe;
    public final /* synthetic */ ky8 Pe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy8(ky8 ky8Var, Context context, int i, z6c z6cVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, z6cVar);
        this.Pe = ky8Var;
        this.Me = bArr;
        this.Ne = i2;
        this.Oe = i3;
        this.Ke = new Path();
        this.Le = new Paint(1);
    }

    @Override // dg2
    public final void k1(Canvas canvas) {
        this.Y4 = 0;
        this.Z4 = this.W4.size() - 1;
        this.a5 = (-cn.M(7.0f)) * this.Pe.H;
        super.k1(canvas);
    }

    @Override // dg2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int b2 = b2(this.Me);
        float a2 = a2(b2);
        float Z1 = Z1(b2);
        RectF rectF = cn.P;
        rectF.set(getPollButtonsLeft(), a2, getPollButtonsRight(), Z1);
        float f = rectF.top;
        float M = cn.M(3.0f);
        ky8 ky8Var = this.Pe;
        rectF.top = cn.V1(M, ky8Var.Z ? -cn.M(3.0f) : 0.0f, ky8Var.H) + f;
        float f2 = rectF.bottom;
        boolean z = ky8Var.Z;
        float M2 = cn.M(3.0f);
        if (!z) {
            M2 = cn.V1(M2, 0.0f, ky8Var.H);
        }
        rectF.bottom = f2 + M2;
        this.Ke.rewind();
        this.Ke.addRoundRect(rectF, cn.M(8.0f), cn.M(8.0f), Path.Direction.CW);
        Paint paint = this.Le;
        paint.setColor(0);
        paint.setShadowLayer(cn.M(2.0f), 0.0f, cn.M(0.66f), d7c.q1(ky8Var.H * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, cn.M(8.0f), cn.M(8.0f), paint);
        canvas.clipPath(this.Ke);
        e1(canvas);
        canvas.restore();
    }

    @Override // dg2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Ne, this.Oe);
    }

    @Override // dg2, android.view.View
    public final void setPressed(boolean z) {
    }
}
