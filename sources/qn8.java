// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qn8 extends hc2 {
    private final Path Ye;
    public final Paint Ze;
    public final /* synthetic */ byte[] af;
    public final /* synthetic */ int bf;
    public final /* synthetic */ int cf;
    public final /* synthetic */ sn8 df;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn8(sn8 sn8Var, Context context, int i, wue wueVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, wueVar);
        this.df = sn8Var;
        this.af = bArr;
        this.bf = i2;
        this.cf = i3;
        this.Ye = new Path();
        this.Ze = new Paint(1);
    }

    @Override // hc2
    public final void l1(Canvas canvas) {
        this.Y4 = 0;
        this.Z4 = this.W4.size() - 1;
        this.a5 = (-pm.M(7.0f)) * this.df.H;
        super.l1(canvas);
    }

    @Override // hc2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int e2 = e2(this.af);
        float d2 = d2(e2);
        float c2 = c2(e2);
        RectF rectF = pm.P;
        rectF.set(getPollButtonsLeft(), d2, getPollButtonsRight(), c2);
        float f = rectF.top;
        float M = pm.M(3.0f);
        sn8 sn8Var = this.df;
        rectF.top = pm.V1(M, sn8Var.Z ? -pm.M(3.0f) : 0.0f, sn8Var.H) + f;
        float f2 = rectF.bottom;
        boolean z = sn8Var.Z;
        float M2 = pm.M(3.0f);
        if (!z) {
            M2 = pm.V1(M2, 0.0f, sn8Var.H);
        }
        rectF.bottom = f2 + M2;
        this.Ye.rewind();
        this.Ye.addRoundRect(rectF, pm.M(8.0f), pm.M(8.0f), Path.Direction.CW);
        Paint paint = this.Ze;
        paint.setColor(0);
        paint.setShadowLayer(pm.M(2.0f), 0.0f, pm.M(0.66f), ave.q1(sn8Var.H * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, pm.M(8.0f), pm.M(8.0f), paint);
        canvas.clipPath(this.Ye);
        f1(canvas);
        canvas.restore();
    }

    @Override // hc2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.bf, this.cf);
    }

    @Override // hc2, android.view.View
    public final void setPressed(boolean z) {
    }
}
