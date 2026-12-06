// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m00 extends i2b {
    Path H0;
    public final float[] I0;
    public final /* synthetic */ short J0;
    public final /* synthetic */ r00 K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m00(r00 r00Var, Context context, nvb nvbVar, k00 k00Var, b20 b20Var, b20 b20Var2, b20 b20Var3, b20 b20Var4, b20 b20Var5, b20 b20Var6, int i) {
        super(context, nvbVar, k00Var, b20Var, null, b20Var2, b20Var3, b20Var4, b20Var5, b20Var6);
        this.K0 = r00Var;
        this.J0 = i;
        this.H0 = new Path();
        this.I0 = new float[8];
    }

    @Override // i2b, android.view.ViewGroup, android.view.View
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

    @Override // i2b
    public final int getFinalHeight() {
        return ul.M(this.J0);
    }

    @Override // i2b
    public final float getRealHeight() {
        return ul.M(this.J0);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        o00 o00Var = this.K0.T1;
        if (o00Var != null) {
            o00Var.invalidate();
        }
    }

    @Override // i2b
    public final void k(int i) {
        this.K0.T1.setRibbonColor(i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = ul.M(12.0f);
        float[] fArr = this.I0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.H0.rewind();
        this.H0.addRoundRect(0.0f, 0.0f, i, i2, this.I0, Path.Direction.CW);
    }
}
