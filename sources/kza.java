// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kza extends d3b {
    public final float[] I0;
    Path J0;
    public final float[] K0;
    public final /* synthetic */ qza L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kza(qza qzaVar, Context context, iwb iwbVar, jea jeaVar, g20 g20Var, g20 g20Var2, g20 g20Var3, g20 g20Var4, g20 g20Var5, g20 g20Var6) {
        super(context, iwbVar, jeaVar, g20Var, null, g20Var2, g20Var3, g20Var4, g20Var5, g20Var6);
        this.L0 = qzaVar;
        this.I0 = new float[3];
        this.J0 = new Path();
        this.K0 = new float[8];
    }

    @Override // d3b
    public final void d(j2b j2bVar) {
        super.d(j2bVar);
        this.L0.X0(true);
    }

    @Override // d3b, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.J0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // d3b
    public final int getFinalHeight() {
        return bm.M(315.0f);
    }

    @Override // d3b
    public final float getRealHeight() {
        return bm.M(315.0f);
    }

    @Override // d3b
    public final void k(int i) {
        qza qzaVar = this.L0;
        ImageView imageView = qzaVar.e2;
        ImageView imageView2 = qzaVar.d2;
        if (imageView2 != null && nwb.H1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && nwb.H1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (m91 m91Var : qzaVar.Q1) {
            Drawable background = m91Var.getBackground();
            io ioVar = (io) m91Var.d;
            if (nwb.H1(background, i, false)) {
                m91Var.invalidate();
            }
            int f = vo2.f(0.33f, i, -1);
            float[] fArr = this.I0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (ioVar.getSizeableBackground() instanceof u2b) {
                ((u2b) ioVar.getSizeableBackground()).b.setColor(HSVToColor);
                ioVar.invalidate();
            } else if (nwb.H1(ioVar.getSizeableBackground(), HSVToColor, false)) {
                ioVar.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = bm.M(12.0f);
        float[] fArr = this.K0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.J0.rewind();
        this.J0.addRoundRect(0.0f, 0.0f, i, i2, this.K0, Path.Direction.CW);
    }
}
