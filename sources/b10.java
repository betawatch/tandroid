// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b10 extends xsa {
    Path L0;
    public final float[] M0;
    public final /* synthetic */ short N0;
    public final /* synthetic */ f10 O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b10(f10 f10Var, Context context, ave aveVar, lz lzVar, t20 t20Var, t20 t20Var2, t20 t20Var3, t20 t20Var4, t20 t20Var5, t20 t20Var6, int i) {
        super(context, aveVar, lzVar, t20Var, null, t20Var2, t20Var3, t20Var4, t20Var5, t20Var6);
        this.O0 = f10Var;
        this.N0 = i;
        this.L0 = new Path();
        this.M0 = new float[8];
    }

    @Override // xsa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.L0);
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

    @Override // xsa
    public final int getFinalHeight() {
        return pm.M(this.N0);
    }

    @Override // xsa
    public final float getRealHeight() {
        return pm.M(this.N0);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        c10 c10Var = this.O0.W1;
        if (c10Var != null) {
            c10Var.invalidate();
        }
    }

    @Override // xsa
    public final void k(int i) {
        this.O0.W1.setRibbonColor(i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = pm.M(12.0f);
        float[] fArr = this.M0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.L0.rewind();
        this.L0.addRoundRect(0.0f, 0.0f, i, i2, this.M0, Path.Direction.CW);
    }
}
