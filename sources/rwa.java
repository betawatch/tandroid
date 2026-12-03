// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rwa extends l0b {
    public final float[] H0;
    Path I0;
    public final float[] J0;
    public final /* synthetic */ xwa K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rwa(xwa xwaVar, Context context, rtb rtbVar, eoa eoaVar, v10 v10Var, v10 v10Var2, v10 v10Var3, v10 v10Var4, v10 v10Var5, v10 v10Var6) {
        super(context, rtbVar, eoaVar, v10Var, null, v10Var2, v10Var3, v10Var4, v10Var5, v10Var6);
        this.K0 = xwaVar;
        this.H0 = new float[3];
        this.I0 = new Path();
        this.J0 = new float[8];
    }

    @Override // l0b
    public final void d(rza rzaVar) {
        super.d(rzaVar);
        this.K0.X0(true);
    }

    @Override // l0b, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.I0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // l0b
    public final int getFinalHeight() {
        return ol.M(315.0f);
    }

    @Override // l0b
    public final float getRealHeight() {
        return ol.M(315.0f);
    }

    @Override // l0b
    public final void k(int i) {
        xwa xwaVar = this.K0;
        ImageView imageView = xwaVar.e2;
        ImageView imageView2 = xwaVar.d2;
        if (imageView2 != null && wtb.F1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && wtb.F1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (a91 a91Var : xwaVar.Q1) {
            Drawable background = a91Var.getBackground();
            un unVar = (un) a91Var.d;
            if (wtb.F1(background, i, false)) {
                a91Var.invalidate();
            }
            int f = lo2.f(0.33f, i, -1);
            float[] fArr = this.H0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (unVar.getSizeableBackground() instanceof c0b) {
                ((c0b) unVar.getSizeableBackground()).b.setColor(HSVToColor);
                unVar.invalidate();
            } else if (wtb.F1(unVar.getSizeableBackground(), HSVToColor, false)) {
                unVar.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = ol.M(12.0f);
        float[] fArr = this.J0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.I0.rewind();
        this.I0.addRoundRect(0.0f, 0.0f, i, i2, this.J0, Path.Direction.CW);
    }
}
