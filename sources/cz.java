// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class cz extends gxa {
    Path H0;
    public final float[] I0;
    public final /* synthetic */ ez J0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz(ez ezVar, Context context, kqb kqbVar, uy uyVar, x00 x00Var, x00 x00Var2, x00 x00Var3, x00 x00Var4, x00 x00Var5, x00 x00Var6) {
        super(context, kqbVar, uyVar, x00Var, null, x00Var2, x00Var3, x00Var4, x00Var5, x00Var6);
        this.J0 = ezVar;
        this.H0 = new Path();
        this.I0 = new float[8];
    }

    @Override // gxa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.H0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // gxa
    public final int getFinalHeight() {
        return gl.M(288.0f);
    }

    @Override // gxa
    public final float getRealHeight() {
        return gl.M(288.0f);
    }

    @Override // gxa
    public final void k(int i) {
        TextView textView = this.J0.W1;
        if (textView == null || !pqb.F1(textView.getBackground(), i, false)) {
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
