// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class s0b extends p4b {
    public final float[] I0;
    Path J0;
    public final float[] K0;
    public final /* synthetic */ y0b L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0b(y0b y0bVar, Context context, ayb aybVar, afa afaVar, f20 f20Var, f20 f20Var2, f20 f20Var3, f20 f20Var4, f20 f20Var5, f20 f20Var6) {
        super(context, aybVar, afaVar, f20Var, null, f20Var2, f20Var3, f20Var4, f20Var5, f20Var6);
        this.L0 = y0bVar;
        this.I0 = new float[3];
        this.J0 = new Path();
        this.K0 = new float[8];
    }

    @Override // p4b
    public final void d(u3b u3bVar) {
        super.d(u3bVar);
        this.L0.X0(true);
    }

    @Override // p4b, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.J0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // p4b
    public final int getFinalHeight() {
        return bm.M(315.0f);
    }

    @Override // p4b
    public final float getRealHeight() {
        return bm.M(315.0f);
    }

    @Override // p4b
    public final void k(int i) {
        y0b y0bVar = this.L0;
        ImageView imageView = y0bVar.e2;
        ImageView imageView2 = y0bVar.d2;
        if (imageView2 != null && eyb.F1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && eyb.F1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (p91 p91Var : y0bVar.Q1) {
            Drawable background = p91Var.getBackground();
            jo joVar = (jo) p91Var.d;
            if (eyb.F1(background, i, false)) {
                p91Var.invalidate();
            }
            int f = hp2.f(0.33f, i, -1);
            float[] fArr = this.I0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (joVar.getSizeableBackground() instanceof f4b) {
                ((f4b) joVar.getSizeableBackground()).b.setColor(HSVToColor);
                joVar.invalidate();
            } else if (eyb.F1(joVar.getSizeableBackground(), HSVToColor, false)) {
                joVar.invalidate();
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
