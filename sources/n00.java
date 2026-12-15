// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class n00 extends p4b {
    Path I0;
    public final float[] J0;
    public final /* synthetic */ p00 K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n00(p00 p00Var, Context context, ayb aybVar, f00 f00Var, f20 f20Var, f20 f20Var2, f20 f20Var3, f20 f20Var4, f20 f20Var5, f20 f20Var6) {
        super(context, aybVar, f00Var, f20Var, null, f20Var2, f20Var3, f20Var4, f20Var5, f20Var6);
        this.K0 = p00Var;
        this.I0 = new Path();
        this.J0 = new float[8];
    }

    @Override // p4b, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.I0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // p4b
    public final int getFinalHeight() {
        return bm.M(288.0f);
    }

    @Override // p4b
    public final float getRealHeight() {
        return bm.M(288.0f);
    }

    @Override // p4b
    public final void k(int i) {
        TextView textView = this.K0.S1;
        if (textView == null || !eyb.F1(textView.getBackground(), i, false)) {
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
