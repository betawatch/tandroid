// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class tz extends tza {
    Path H0;
    public final float[] I0;
    public final /* synthetic */ short J0;
    public final /* synthetic */ yz K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public tz(yz yzVar, Context context, atb atbVar, rz rzVar, i10 i10Var, i10 i10Var2, i10 i10Var3, i10 i10Var4, i10 i10Var5, i10 i10Var6, int i) {
        super(context, atbVar, rzVar, i10Var, null, i10Var2, i10Var3, i10Var4, i10Var5, i10Var6);
        this.K0 = yzVar;
        this.J0 = i;
        this.H0 = new Path();
        this.I0 = new float[8];
    }

    @Override // tza, android.view.ViewGroup, android.view.View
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

    @Override // tza
    public final int getFinalHeight() {
        return gl.M(this.J0);
    }

    @Override // tza
    public final float getRealHeight() {
        return gl.M(this.J0);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        vz vzVar = this.K0.T1;
        if (vzVar != null) {
            vzVar.invalidate();
        }
    }

    @Override // tza
    public final void k(int i) {
        this.K0.T1.setRibbonColor(i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = gl.M(12.0f);
        float[] fArr = this.I0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.H0.rewind();
        this.H0.addRoundRect(0.0f, 0.0f, i, i2, this.I0, Path.Direction.CW);
    }
}
