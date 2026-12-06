// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class h00 extends i2b {
    Path H0;
    public final float[] I0;
    public final /* synthetic */ j00 J0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h00(j00 j00Var, Context context, nvb nvbVar, zz zzVar, b20 b20Var, b20 b20Var2, b20 b20Var3, b20 b20Var4, b20 b20Var5, b20 b20Var6) {
        super(context, nvbVar, zzVar, b20Var, null, b20Var2, b20Var3, b20Var4, b20Var5, b20Var6);
        this.J0 = j00Var;
        this.H0 = new Path();
        this.I0 = new float[8];
    }

    @Override // i2b, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.H0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // i2b
    public final int getFinalHeight() {
        return ul.M(288.0f);
    }

    @Override // i2b
    public final float getRealHeight() {
        return ul.M(288.0f);
    }

    @Override // i2b
    public final void k(int i) {
        TextView textView = this.J0.S1;
        if (textView == null || !svb.H1(textView.getBackground(), i, false)) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = ul.M(12.0f);
        float[] fArr = this.I0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.H0.rewind();
        this.H0.addRoundRect(0.0f, 0.0f, i, i2, this.I0, Path.Direction.CW);
    }
}
