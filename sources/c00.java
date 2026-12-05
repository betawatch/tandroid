// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c00 extends z1b {
    Path H0;
    public final float[] I0;
    public final /* synthetic */ e00 J0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c00(e00 e00Var, Context context, hvb hvbVar, uz uzVar, w10 w10Var, w10 w10Var2, w10 w10Var3, w10 w10Var4, w10 w10Var5, w10 w10Var6) {
        super(context, hvbVar, uzVar, w10Var, null, w10Var2, w10Var3, w10Var4, w10Var5, w10Var6);
        this.J0 = e00Var;
        this.H0 = new Path();
        this.I0 = new float[8];
    }

    @Override // z1b, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.H0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // z1b
    public final int getFinalHeight() {
        return pl.M(288.0f);
    }

    @Override // z1b
    public final float getRealHeight() {
        return pl.M(288.0f);
    }

    @Override // z1b
    public final void k(int i) {
        TextView textView = this.J0.S1;
        if (textView == null || !lvb.F1(textView.getBackground(), i, false)) {
            return;
        }
        textView.invalidate();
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
