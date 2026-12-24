// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class t10 extends ieb {
    Path L0;
    public final float[] M0;
    public final /* synthetic */ v10 N0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t10(v10 v10Var, Context context, h8c h8cVar, l10 l10Var, q30 q30Var, q30 q30Var2, q30 q30Var3, q30 q30Var4, q30 q30Var5, q30 q30Var6) {
        super(context, h8cVar, l10Var, q30Var, null, q30Var2, q30Var3, q30Var4, q30Var5, q30Var6);
        this.N0 = v10Var;
        this.L0 = new Path();
        this.M0 = new float[8];
    }

    @Override // ieb, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.L0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // ieb
    public final int getFinalHeight() {
        return cn.M(288.0f);
    }

    @Override // ieb
    public final float getRealHeight() {
        return cn.M(288.0f);
    }

    @Override // ieb
    public final void k(int i) {
        TextView textView = this.N0.V1;
        if (textView == null || !l8c.G1(textView.getBackground(), i, false)) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = cn.M(12.0f);
        float[] fArr = this.M0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.L0.rewind();
        this.L0.addRoundRect(0.0f, 0.0f, i, i2, this.M0, Path.Direction.CW);
    }
}
