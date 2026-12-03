// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class nn8 extends md2 {
    private final Path Pd;
    public final Paint Qd;
    public final /* synthetic */ byte[] Rd;
    public final /* synthetic */ int Sd;
    public final /* synthetic */ int Td;
    public final /* synthetic */ pn8 Ud;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nn8(pn8 pn8Var, Context context, int i, stb stbVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, stbVar);
        this.Ud = pn8Var;
        this.Rd = bArr;
        this.Sd = i2;
        this.Td = i3;
        this.Pd = new Path();
        this.Qd = new Paint(1);
    }

    @Override // md2
    public final void j1(Canvas canvas) {
        this.V4 = 0;
        this.W4 = this.T4.size() - 1;
        this.X4 = (-pl.M(7.0f)) * this.Ud.E;
        super.j1(canvas);
    }

    @Override // md2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int Y1 = Y1(this.Rd);
        float X1 = X1(Y1);
        float W1 = W1(Y1);
        RectF rectF = pl.P;
        rectF.set(getPollButtonsLeft(), X1, getPollButtonsRight(), W1);
        float f = rectF.top;
        float M = pl.M(3.0f);
        pn8 pn8Var = this.Ud;
        rectF.top = pl.T1(M, pn8Var.W ? -pl.M(3.0f) : 0.0f, pn8Var.E) + f;
        float f2 = rectF.bottom;
        boolean z = pn8Var.W;
        float M2 = pl.M(3.0f);
        if (!z) {
            M2 = pl.T1(M2, 0.0f, pn8Var.E);
        }
        rectF.bottom = f2 + M2;
        this.Pd.rewind();
        this.Pd.addRoundRect(rectF, pl.M(8.0f), pl.M(8.0f), Path.Direction.CW);
        Paint paint = this.Qd;
        paint.setColor(0);
        paint.setShadowLayer(pl.M(2.0f), 0.0f, pl.M(0.66f), wtb.p1(pn8Var.E * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, pl.M(8.0f), pl.M(8.0f), paint);
        canvas.clipPath(this.Pd);
        d1(canvas);
        canvas.restore();
    }

    @Override // md2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Sd, this.Td);
    }

    @Override // md2, android.view.View
    public final void setPressed(boolean z) {
    }
}
