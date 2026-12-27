// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v10 extends ddb {
    Path L0;
    public final float[] M0;
    public final /* synthetic */ short N0;
    public final /* synthetic */ a20 O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v10(a20 a20Var, Context context, bqd bqdVar, f00 f00Var, o30 o30Var, o30 o30Var2, o30 o30Var3, o30 o30Var4, o30 o30Var5, o30 o30Var6, int i) {
        super(context, bqdVar, f00Var, o30Var, null, o30Var2, o30Var3, o30Var4, o30Var5, o30Var6);
        this.O0 = a20Var;
        this.N0 = i;
        this.L0 = new Path();
        this.M0 = new float[8];
    }

    @Override // ddb, android.view.ViewGroup, android.view.View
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

    @Override // ddb
    public final int getFinalHeight() {
        return an.M(this.N0);
    }

    @Override // ddb
    public final float getRealHeight() {
        return an.M(this.N0);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        x10 x10Var = this.O0.W1;
        if (x10Var != null) {
            x10Var.invalidate();
        }
    }

    @Override // ddb
    public final void k(int i) {
        this.O0.W1.setRibbonColor(i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = an.M(12.0f);
        float[] fArr = this.M0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.L0.rewind();
        this.L0.addRoundRect(0.0f, 0.0f, i, i2, this.M0, Path.Direction.CW);
    }
}
