// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class d9b extends ddb {
    public final float[] L0;
    Path M0;
    public final float[] N0;
    public final /* synthetic */ j9b O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9b(j9b j9bVar, Context context, bqd bqdVar, xia xiaVar, o30 o30Var, o30 o30Var2, o30 o30Var3, o30 o30Var4, o30 o30Var5, o30 o30Var6) {
        super(context, bqdVar, xiaVar, o30Var, null, o30Var2, o30Var3, o30Var4, o30Var5, o30Var6);
        this.O0 = j9bVar;
        this.L0 = new float[3];
        this.M0 = new Path();
        this.N0 = new float[8];
    }

    @Override // ddb
    public final void d(jcb jcbVar) {
        super.d(jcbVar);
        this.O0.Y0(true);
    }

    @Override // ddb, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.M0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // ddb
    public final int getFinalHeight() {
        return an.M(315.0f);
    }

    @Override // ddb
    public final float getRealHeight() {
        return an.M(315.0f);
    }

    @Override // ddb
    public final void k(int i) {
        j9b j9bVar = this.O0;
        ImageView imageView = j9bVar.h2;
        ImageView imageView2 = j9bVar.g2;
        if (imageView2 != null && fqd.G1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && fqd.G1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (ya1 ya1Var : j9bVar.T1) {
            Drawable background = ya1Var.getBackground();
            ip ipVar = (ip) ya1Var.d;
            if (fqd.G1(background, i, false)) {
                ya1Var.invalidate();
            }
            int f = fr2.f(0.33f, i, -1);
            float[] fArr = this.L0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (ipVar.getSizeableBackground() instanceof ucb) {
                ((ucb) ipVar.getSizeableBackground()).b.setColor(HSVToColor);
                ipVar.invalidate();
            } else if (fqd.G1(ipVar.getSizeableBackground(), HSVToColor, false)) {
                ipVar.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = an.M(12.0f);
        float[] fArr = this.N0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.M0.rewind();
        this.M0.addRoundRect(0.0f, 0.0f, i, i2, this.N0, Path.Direction.CW);
    }
}
