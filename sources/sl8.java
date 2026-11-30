// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sl8 extends fc2 {
    private final Path Md;
    public final Paint Nd;
    public final /* synthetic */ byte[] Od;
    public final /* synthetic */ int Pd;
    public final /* synthetic */ int Qd;
    public final /* synthetic */ ul8 Rd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl8(ul8 ul8Var, Context context, int i, trb trbVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, trbVar);
        this.Rd = ul8Var;
        this.Od = bArr;
        this.Pd = i2;
        this.Qd = i3;
        this.Md = new Path();
        this.Nd = new Paint(1);
    }

    @Override // fc2
    public final void j1(Canvas canvas) {
        this.S4 = 0;
        this.T4 = this.Q4.size() - 1;
        this.U4 = (-hl.M(7.0f)) * this.Rd.E;
        super.j1(canvas);
    }

    @Override // fc2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int Y1 = Y1(this.Od);
        float X1 = X1(Y1);
        float W1 = W1(Y1);
        RectF rectF = hl.P;
        rectF.set(getPollButtonsLeft(), X1, getPollButtonsRight(), W1);
        float f = rectF.top;
        float M = hl.M(3.0f);
        ul8 ul8Var = this.Rd;
        rectF.top = hl.S1(M, ul8Var.W ? -hl.M(3.0f) : 0.0f, ul8Var.E) + f;
        float f2 = rectF.bottom;
        boolean z = ul8Var.W;
        float M2 = hl.M(3.0f);
        if (!z) {
            M2 = hl.S1(M2, 0.0f, ul8Var.E);
        }
        rectF.bottom = f2 + M2;
        this.Md.rewind();
        this.Md.addRoundRect(rectF, hl.M(8.0f), hl.M(8.0f), Path.Direction.CW);
        Paint paint = this.Nd;
        paint.setColor(0);
        paint.setShadowLayer(hl.M(2.0f), 0.0f, hl.M(0.66f), xrb.p1(ul8Var.E * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, hl.M(8.0f), hl.M(8.0f), paint);
        canvas.clipPath(this.Md);
        d1(canvas);
        canvas.restore();
    }

    @Override // fc2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Pd, this.Qd);
    }

    @Override // fc2, android.view.View
    public final void setPressed(boolean z) {
    }
}
