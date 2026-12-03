// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class b00 extends l0b {
    Path H0;
    public final float[] I0;
    public final /* synthetic */ d00 J0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b00(d00 d00Var, Context context, rtb rtbVar, tz tzVar, v10 v10Var, v10 v10Var2, v10 v10Var3, v10 v10Var4, v10 v10Var5, v10 v10Var6) {
        super(context, rtbVar, tzVar, v10Var, null, v10Var2, v10Var3, v10Var4, v10Var5, v10Var6);
        this.J0 = d00Var;
        this.H0 = new Path();
        this.I0 = new float[8];
    }

    @Override // l0b, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.H0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // l0b
    public final int getFinalHeight() {
        return ol.M(288.0f);
    }

    @Override // l0b
    public final float getRealHeight() {
        return ol.M(288.0f);
    }

    @Override // l0b
    public final void k(int i) {
        TextView textView = this.J0.S1;
        if (textView == null || !wtb.F1(textView.getBackground(), i, false)) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = ol.M(12.0f);
        float[] fArr = this.I0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.H0.rewind();
        this.H0.addRoundRect(0.0f, 0.0f, i, i2, this.I0, Path.Direction.CW);
    }
}
