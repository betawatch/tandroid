// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d1c extends qd2 {
    private final Path Nd;
    public final Paint Od;
    public final /* synthetic */ int Pd;
    public final /* synthetic */ int Qd;
    public final /* synthetic */ int Rd;
    public final /* synthetic */ f1c Sd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1c(f1c f1cVar, Context context, int i, nvb nvbVar, int i2, int i3, int i4) {
        super(context, i, false, null, nvbVar);
        this.Sd = f1cVar;
        this.Pd = i2;
        this.Qd = i3;
        this.Rd = i4;
        this.Nd = new Path();
        this.Od = new Paint(1);
    }

    @Override // qd2
    public final void i1(Canvas canvas) {
        this.U4 = 0;
        this.V4 = this.S4.size() - 1;
        super.i1(canvas);
    }

    @Override // qd2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int d2 = d2(this.Pd);
        float W1 = W1(d2);
        float V1 = V1(d2);
        RectF rectF = ul.P;
        rectF.set(getPollButtonsLeft(), W1, getPollButtonsRight(), V1);
        this.Nd.rewind();
        this.Nd.addRoundRect(rectF, ul.M(8.0f), ul.M(8.0f), Path.Direction.CW);
        Paint paint = this.Od;
        paint.setColor(0);
        paint.setShadowLayer(ul.M(2.0f), 0.0f, ul.M(0.66f), svb.r1(this.Sd.y * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, ul.M(8.0f), ul.M(8.0f), paint);
        canvas.clipPath(this.Nd);
        c1(canvas);
        canvas.restore();
    }

    @Override // qd2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Qd, this.Rd);
    }

    @Override // qd2, android.view.View
    public final void setPressed(boolean z) {
    }
}
