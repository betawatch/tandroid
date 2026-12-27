// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dz8 extends wf2 {
    private final Path Ke;
    public final Paint Le;
    public final /* synthetic */ byte[] Me;
    public final /* synthetic */ int Ne;
    public final /* synthetic */ int Oe;
    public final /* synthetic */ fz8 Pe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz8(fz8 fz8Var, Context context, int i, krd krdVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, krdVar);
        this.Pe = fz8Var;
        this.Me = bArr;
        this.Ne = i2;
        this.Oe = i3;
        this.Ke = new Path();
        this.Le = new Paint(1);
    }

    @Override // wf2
    public final void l1(Canvas canvas) {
        this.Y4 = 0;
        this.Z4 = this.W4.size() - 1;
        this.a5 = (-an.M(7.0f)) * this.Pe.H;
        super.l1(canvas);
    }

    @Override // wf2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int c2 = c2(this.Me);
        float b2 = b2(c2);
        float a2 = a2(c2);
        RectF rectF = an.P;
        rectF.set(getPollButtonsLeft(), b2, getPollButtonsRight(), a2);
        float f = rectF.top;
        float M = an.M(3.0f);
        fz8 fz8Var = this.Pe;
        rectF.top = an.V1(M, fz8Var.Z ? -an.M(3.0f) : 0.0f, fz8Var.H) + f;
        float f2 = rectF.bottom;
        boolean z = fz8Var.Z;
        float M2 = an.M(3.0f);
        if (!z) {
            M2 = an.V1(M2, 0.0f, fz8Var.H);
        }
        rectF.bottom = f2 + M2;
        this.Ke.rewind();
        this.Ke.addRoundRect(rectF, an.M(8.0f), an.M(8.0f), Path.Direction.CW);
        Paint paint = this.Le;
        paint.setColor(0);
        paint.setShadowLayer(an.M(2.0f), 0.0f, an.M(0.66f), ord.q1(fz8Var.H * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, an.M(8.0f), an.M(8.0f), paint);
        canvas.clipPath(this.Ke);
        f1(canvas);
        canvas.restore();
    }

    @Override // wf2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Ne, this.Oe);
    }

    @Override // wf2, android.view.View
    public final void setPressed(boolean z) {
    }
}
