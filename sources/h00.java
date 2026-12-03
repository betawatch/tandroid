// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class h00 extends m0b {
    Path H0;
    public final float[] I0;
    public final /* synthetic */ short J0;
    public final /* synthetic */ m00 K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public h00(m00 m00Var, Context context, stb stbVar, f00 f00Var, w10 w10Var, w10 w10Var2, w10 w10Var3, w10 w10Var4, w10 w10Var5, w10 w10Var6, int i) {
        super(context, stbVar, f00Var, w10Var, null, w10Var2, w10Var3, w10Var4, w10Var5, w10Var6);
        this.K0 = m00Var;
        this.J0 = i;
        this.H0 = new Path();
        this.I0 = new float[8];
    }

    @Override // m0b, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.H0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.b) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // m0b
    public final int getFinalHeight() {
        return pl.M(this.J0);
    }

    @Override // m0b
    public final float getRealHeight() {
        return pl.M(this.J0);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        j00 j00Var = this.K0.T1;
        if (j00Var != null) {
            j00Var.invalidate();
        }
    }

    @Override // m0b
    public final void k(int i) {
        this.K0.T1.setRibbonColor(i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = pl.M(12.0f);
        float[] fArr = this.I0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.H0.rewind();
        this.H0.addRoundRect(0.0f, 0.0f, i, i2, this.I0, Path.Direction.CW);
    }
}
