// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class g10 extends r4b {
    Path L0;
    public final float[] M0;
    public final /* synthetic */ short N0;
    public final /* synthetic */ l10 O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g10(l10 l10Var, Context context, ule uleVar, qz qzVar, z20 z20Var, z20 z20Var2, z20 z20Var3, z20 z20Var4, z20 z20Var5, z20 z20Var6, int i) {
        super(context, uleVar, qzVar, z20Var, null, z20Var2, z20Var3, z20Var4, z20Var5, z20Var6);
        this.O0 = l10Var;
        this.N0 = i;
        this.L0 = new Path();
        this.M0 = new float[8];
    }

    @Override // r4b, android.view.ViewGroup, android.view.View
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

    @Override // r4b
    public final int getFinalHeight() {
        return nm.M(this.N0);
    }

    @Override // r4b
    public final float getRealHeight() {
        return nm.M(this.N0);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        i10 i10Var = this.O0.W1;
        if (i10Var != null) {
            i10Var.invalidate();
        }
    }

    @Override // r4b
    public final void k(int i) {
        this.O0.W1.setRibbonColor(i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = nm.M(12.0f);
        float[] fArr = this.M0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.L0.rewind();
        this.L0.addRoundRect(0.0f, 0.0f, i, i2, this.M0, Path.Direction.CW);
    }
}
