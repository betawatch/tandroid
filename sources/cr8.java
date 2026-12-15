// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cr8 extends yd2 {
    private final Path je;
    public final Paint ke;
    public final /* synthetic */ byte[] le;
    public final /* synthetic */ int me;
    public final /* synthetic */ int ne;
    public final /* synthetic */ er8 oe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr8(er8 er8Var, Context context, int i, ayb aybVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, aybVar);
        this.oe = er8Var;
        this.le = bArr;
        this.me = i2;
        this.ne = i3;
        this.je = new Path();
        this.ke = new Paint(1);
    }

    @Override // yd2
    public final void i1(Canvas canvas) {
        this.V4 = 0;
        this.W4 = this.T4.size() - 1;
        this.X4 = (-bm.M(7.0f)) * this.oe.E;
        super.i1(canvas);
    }

    @Override // yd2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int X1 = X1(this.le);
        float W1 = W1(X1);
        float V1 = V1(X1);
        RectF rectF = bm.P;
        rectF.set(getPollButtonsLeft(), W1, getPollButtonsRight(), V1);
        float f = rectF.top;
        float M = bm.M(3.0f);
        er8 er8Var = this.oe;
        rectF.top = bm.U1(M, er8Var.W ? -bm.M(3.0f) : 0.0f, er8Var.E) + f;
        float f2 = rectF.bottom;
        boolean z = er8Var.W;
        float M2 = bm.M(3.0f);
        if (!z) {
            M2 = bm.U1(M2, 0.0f, er8Var.E);
        }
        rectF.bottom = f2 + M2;
        this.je.rewind();
        this.je.addRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
        Paint paint = this.ke;
        paint.setColor(0);
        paint.setShadowLayer(bm.M(2.0f), 0.0f, bm.M(0.66f), eyb.p1(er8Var.E * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), paint);
        canvas.clipPath(this.je);
        c1(canvas);
        canvas.restore();
    }

    @Override // yd2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.me, this.ne);
    }

    @Override // yd2, android.view.View
    public final void setPressed(boolean z) {
    }
}
