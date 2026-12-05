// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gya extends z1b {
    public final float[] H0;
    Path I0;
    public final float[] J0;
    public final /* synthetic */ mya K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gya(mya myaVar, Context context, hvb hvbVar, yma ymaVar, w10 w10Var, w10 w10Var2, w10 w10Var3, w10 w10Var4, w10 w10Var5, w10 w10Var6) {
        super(context, hvbVar, ymaVar, w10Var, null, w10Var2, w10Var3, w10Var4, w10Var5, w10Var6);
        this.K0 = myaVar;
        this.H0 = new float[3];
        this.I0 = new Path();
        this.J0 = new float[8];
    }

    @Override // z1b
    public final void d(f1b f1bVar) {
        super.d(f1bVar);
        this.K0.X0(true);
    }

    @Override // z1b, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.I0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // z1b
    public final int getFinalHeight() {
        return pl.M(315.0f);
    }

    @Override // z1b
    public final float getRealHeight() {
        return pl.M(315.0f);
    }

    @Override // z1b
    public final void k(int i) {
        mya myaVar = this.K0;
        ImageView imageView = myaVar.e2;
        ImageView imageView2 = myaVar.d2;
        if (imageView2 != null && lvb.F1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && lvb.F1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (b91 b91Var : myaVar.Q1) {
            Drawable background = b91Var.getBackground();
            vn vnVar = (vn) b91Var.d;
            if (lvb.F1(background, i, false)) {
                b91Var.invalidate();
            }
            int f = mo2.f(0.33f, i, -1);
            float[] fArr = this.H0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (vnVar.getSizeableBackground() instanceof q1b) {
                ((q1b) vnVar.getSizeableBackground()).b.setColor(HSVToColor);
                vnVar.invalidate();
            } else if (lvb.F1(vnVar.getSizeableBackground(), HSVToColor, false)) {
                vnVar.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = pl.M(12.0f);
        float[] fArr = this.J0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.I0.rewind();
        this.I0.addRoundRect(0.0f, 0.0f, i, i2, this.J0, Path.Direction.CW);
    }
}
