// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class oz extends tza {
    Path H0;
    public final float[] I0;
    public final /* synthetic */ qz J0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz(qz qzVar, Context context, atb atbVar, gz gzVar, i10 i10Var, i10 i10Var2, i10 i10Var3, i10 i10Var4, i10 i10Var5, i10 i10Var6) {
        super(context, atbVar, gzVar, i10Var, null, i10Var2, i10Var3, i10Var4, i10Var5, i10Var6);
        this.J0 = qzVar;
        this.H0 = new Path();
        this.I0 = new float[8];
    }

    @Override // tza, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.H0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // tza
    public final int getFinalHeight() {
        return gl.M(288.0f);
    }

    @Override // tza
    public final float getRealHeight() {
        return gl.M(288.0f);
    }

    @Override // tza
    public final void k(int i) {
        TextView textView = this.J0.S1;
        if (textView == null || !etb.F1(textView.getBackground(), i, false)) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = gl.M(12.0f);
        float[] fArr = this.I0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.H0.rewind();
        this.H0.addRoundRect(0.0f, 0.0f, i, i2, this.I0, Path.Direction.CW);
    }
}
