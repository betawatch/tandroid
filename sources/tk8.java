// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tk8 extends bd2 {
    private final Path Md;
    public final Paint Nd;
    public final /* synthetic */ byte[] Od;
    public final /* synthetic */ int Pd;
    public final /* synthetic */ int Qd;
    public final /* synthetic */ vk8 Rd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk8(vk8 vk8Var, Context context, int i, wqb wqbVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, wqbVar);
        this.Rd = vk8Var;
        this.Od = bArr;
        this.Pd = i2;
        this.Qd = i3;
        this.Md = new Path();
        this.Nd = new Paint(1);
    }

    @Override // bd2
    public final void j1(Canvas canvas) {
        this.S4 = 0;
        this.T4 = this.Q4.size() - 1;
        this.U4 = (-hm.L(7.0f)) * this.Rd.E;
        super.j1(canvas);
    }

    @Override // bd2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int Y1 = Y1(this.Od);
        float X1 = X1(Y1);
        float W1 = W1(Y1);
        RectF rectF = hm.P;
        rectF.set(getPollButtonsLeft(), X1, getPollButtonsRight(), W1);
        float f = rectF.top;
        float L = hm.L(3.0f);
        vk8 vk8Var = this.Rd;
        rectF.top = hm.R1(L, vk8Var.W ? -hm.L(3.0f) : 0.0f, vk8Var.E) + f;
        float f2 = rectF.bottom;
        boolean z = vk8Var.W;
        float L2 = hm.L(3.0f);
        if (!z) {
            L2 = hm.R1(L2, 0.0f, vk8Var.E);
        }
        rectF.bottom = f2 + L2;
        this.Md.rewind();
        this.Md.addRoundRect(rectF, hm.L(8.0f), hm.L(8.0f), Path.Direction.CW);
        Paint paint = this.Nd;
        paint.setColor(0);
        paint.setShadowLayer(hm.L(2.0f), 0.0f, hm.L(0.66f), brb.p1(vk8Var.E * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, hm.L(8.0f), hm.L(8.0f), paint);
        canvas.clipPath(this.Md);
        d1(canvas);
        canvas.restore();
    }

    @Override // bd2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Pd, this.Qd);
    }

    @Override // bd2, android.view.View
    public final void setPressed(boolean z) {
    }
}
