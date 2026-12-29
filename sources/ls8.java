// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ls8 extends pd2 {
    private final Path Ye;
    public final Paint Ze;
    public final /* synthetic */ byte[] af;
    public final /* synthetic */ int bf;
    public final /* synthetic */ int cf;
    public final /* synthetic */ ns8 df;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls8(ns8 ns8Var, Context context, int i, ule uleVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, uleVar);
        this.df = ns8Var;
        this.af = bArr;
        this.bf = i2;
        this.cf = i3;
        this.Ye = new Path();
        this.Ze = new Paint(1);
    }

    @Override // pd2
    public final void l1(Canvas canvas) {
        this.Y4 = 0;
        this.Z4 = this.W4.size() - 1;
        this.a5 = (-nm.M(7.0f)) * this.df.H;
        super.l1(canvas);
    }

    @Override // pd2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int e2 = e2(this.af);
        float d2 = d2(e2);
        float c2 = c2(e2);
        RectF rectF = nm.P;
        rectF.set(getPollButtonsLeft(), d2, getPollButtonsRight(), c2);
        float f = rectF.top;
        float M = nm.M(3.0f);
        ns8 ns8Var = this.df;
        rectF.top = nm.V1(M, ns8Var.Z ? -nm.M(3.0f) : 0.0f, ns8Var.H) + f;
        float f2 = rectF.bottom;
        boolean z = ns8Var.Z;
        float M2 = nm.M(3.0f);
        if (!z) {
            M2 = nm.V1(M2, 0.0f, ns8Var.H);
        }
        rectF.bottom = f2 + M2;
        this.Ye.rewind();
        this.Ye.addRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), Path.Direction.CW);
        Paint paint = this.Ze;
        paint.setColor(0);
        paint.setShadowLayer(nm.M(2.0f), 0.0f, nm.M(0.66f), yle.q1(ns8Var.H * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), paint);
        canvas.clipPath(this.Ye);
        f1(canvas);
        canvas.restore();
    }

    @Override // pd2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.bf, this.cf);
    }

    @Override // pd2, android.view.View
    public final void setPressed(boolean z) {
    }
}
