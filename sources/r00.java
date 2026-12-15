// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class r00 extends l4b {
    Path I0;
    public final float[] J0;
    public final /* synthetic */ short K0;
    public final /* synthetic */ w00 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public r00(w00 w00Var, Context context, rxb rxbVar, uz uzVar, f20 f20Var, f20 f20Var2, f20 f20Var3, f20 f20Var4, f20 f20Var5, f20 f20Var6, int i) {
        super(context, rxbVar, uzVar, f20Var, null, f20Var2, f20Var3, f20Var4, f20Var5, f20Var6);
        this.L0 = w00Var;
        this.K0 = i;
        this.I0 = new Path();
        this.J0 = new float[8];
    }

    @Override // l4b, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.I0);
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

    @Override // l4b
    public final int getFinalHeight() {
        return bm.M(this.K0);
    }

    @Override // l4b
    public final float getRealHeight() {
        return bm.M(this.K0);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        t00 t00Var = this.L0.T1;
        if (t00Var != null) {
            t00Var.invalidate();
        }
    }

    @Override // l4b
    public final void k(int i) {
        this.L0.T1.setRibbonColor(i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = bm.M(12.0f);
        float[] fArr = this.J0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.I0.rewind();
        this.I0.addRoundRect(0.0f, 0.0f, i, i2, this.J0, Path.Direction.CW);
    }
}
