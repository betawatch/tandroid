// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cz extends oya {
    Path H0;
    public final float[] I0;
    public final /* synthetic */ ez J0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz(ez ezVar, Context context, trb trbVar, uy uyVar, x00 x00Var, x00 x00Var2, x00 x00Var3, x00 x00Var4, x00 x00Var5, x00 x00Var6) {
        super(context, trbVar, uyVar, x00Var, null, x00Var2, x00Var3, x00Var4, x00Var5, x00Var6);
        this.J0 = ezVar;
        this.H0 = new Path();
        this.I0 = new float[8];
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.H0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // oya
    public final int getFinalHeight() {
        return hl.M(288.0f);
    }

    @Override // oya
    public final float getRealHeight() {
        return hl.M(288.0f);
    }

    @Override // oya
    public final void k(int i) {
        TextView textView = this.J0.W1;
        if (textView == null || !xrb.F1(textView.getBackground(), i, false)) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = hl.M(12.0f);
        float[] fArr = this.I0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.H0.rewind();
        this.H0.addRoundRect(0.0f, 0.0f, i, i2, this.I0, Path.Direction.CW);
    }
}
