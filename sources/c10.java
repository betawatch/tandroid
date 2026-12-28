// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class c10 extends y2b {
    Path L0;
    public final float[] M0;
    public final /* synthetic */ e10 N0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c10(e10 e10Var, Context context, wie wieVar, u00 u00Var, z20 z20Var, z20 z20Var2, z20 z20Var3, z20 z20Var4, z20 z20Var5, z20 z20Var6) {
        super(context, wieVar, u00Var, z20Var, null, z20Var2, z20Var3, z20Var4, z20Var5, z20Var6);
        this.N0 = e10Var;
        this.L0 = new Path();
        this.M0 = new float[8];
    }

    @Override // y2b, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.L0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // y2b
    public final int getFinalHeight() {
        return nm.M(288.0f);
    }

    @Override // y2b
    public final float getRealHeight() {
        return nm.M(288.0f);
    }

    @Override // y2b
    public final void k(int i) {
        TextView textView = this.N0.V1;
        if (textView == null || !aje.G1(textView.getBackground(), i, false)) {
            return;
        }
        textView.invalidate();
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
