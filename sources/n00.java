// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class n00 extends d3b {
    Path I0;
    public final float[] J0;
    public final /* synthetic */ p00 K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n00(p00 p00Var, Context context, iwb iwbVar, f00 f00Var, g20 g20Var, g20 g20Var2, g20 g20Var3, g20 g20Var4, g20 g20Var5, g20 g20Var6) {
        super(context, iwbVar, f00Var, g20Var, null, g20Var2, g20Var3, g20Var4, g20Var5, g20Var6);
        this.K0 = p00Var;
        this.I0 = new Path();
        this.J0 = new float[8];
    }

    @Override // d3b, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.I0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // d3b
    public final int getFinalHeight() {
        return bm.M(288.0f);
    }

    @Override // d3b
    public final float getRealHeight() {
        return bm.M(288.0f);
    }

    @Override // d3b
    public final void k(int i) {
        TextView textView = this.K0.S1;
        if (textView == null || !nwb.H1(textView.getBackground(), i, false)) {
            return;
        }
        textView.invalidate();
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
