// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hpa extends xsa {
    public final float[] L0;
    Path M0;
    public final float[] N0;
    public final /* synthetic */ mpa O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hpa(mpa mpaVar, Context context, ave aveVar, j1a j1aVar, t20 t20Var, t20 t20Var2, t20 t20Var3, t20 t20Var4, t20 t20Var5, t20 t20Var6) {
        super(context, aveVar, j1aVar, t20Var, null, t20Var2, t20Var3, t20Var4, t20Var5, t20Var6);
        this.O0 = mpaVar;
        this.L0 = new float[3];
        this.M0 = new Path();
        this.N0 = new float[8];
    }

    @Override // xsa
    public final void d(fsa fsaVar) {
        super.d(fsaVar);
        this.O0.Y0(true);
    }

    @Override // xsa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.M0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // xsa
    public final int getFinalHeight() {
        return pm.M(315.0f);
    }

    @Override // xsa
    public final float getRealHeight() {
        return pm.M(315.0f);
    }

    @Override // xsa
    public final void k(int i) {
        mpa mpaVar = this.O0;
        ImageView imageView = mpaVar.h2;
        ImageView imageView2 = mpaVar.g2;
        if (imageView2 != null && eve.G1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && eve.G1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (a10 a10Var : mpaVar.T1) {
            Drawable background = a10Var.getBackground();
            xo xoVar = (xo) a10Var.d;
            if (eve.G1(background, i, false)) {
                a10Var.invalidate();
            }
            int f = im2.f(0.33f, i, -1);
            float[] fArr = this.L0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (xoVar.getSizeableBackground() instanceof psa) {
                ((psa) xoVar.getSizeableBackground()).b.setColor(HSVToColor);
                xoVar.invalidate();
            } else if (eve.G1(xoVar.getSizeableBackground(), HSVToColor, false)) {
                xoVar.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = pm.M(12.0f);
        float[] fArr = this.N0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.M0.rewind();
        this.M0.addRoundRect(0.0f, 0.0f, i, i2, this.N0, Path.Direction.CW);
    }
}
