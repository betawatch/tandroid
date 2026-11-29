// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class c00 extends oxa {
    Path H0;
    public final float[] I0;
    public final /* synthetic */ e00 J0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c00(e00 e00Var, Context context, wqb wqbVar, uz uzVar, x10 x10Var, x10 x10Var2, x10 x10Var3, x10 x10Var4, x10 x10Var5, x10 x10Var6) {
        super(context, wqbVar, uzVar, x10Var, null, x10Var2, x10Var3, x10Var4, x10Var5, x10Var6);
        this.J0 = e00Var;
        this.H0 = new Path();
        this.I0 = new float[8];
    }

    @Override // oxa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.H0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // oxa
    public final int getFinalHeight() {
        return hm.L(288.0f);
    }

    @Override // oxa
    public final float getRealHeight() {
        return hm.L(288.0f);
    }

    @Override // oxa
    public final void k(int i) {
        TextView textView = this.J0.W1;
        if (textView == null || !brb.F1(textView.getBackground(), i, false)) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float L = hm.L(12.0f);
        float[] fArr = this.I0;
        fArr[3] = L;
        fArr[2] = L;
        fArr[1] = L;
        fArr[0] = L;
        this.H0.rewind();
        this.H0.addRoundRect(0.0f, 0.0f, i, i2, this.I0, Path.Direction.CW);
    }
}
