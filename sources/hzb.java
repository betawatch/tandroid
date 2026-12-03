// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class hzb extends ld2 {
    private final Path Pd;
    public final Paint Qd;
    public final /* synthetic */ int Rd;
    public final /* synthetic */ int Sd;
    public final /* synthetic */ int Td;
    public final /* synthetic */ jzb Ud;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hzb(jzb jzbVar, Context context, int i, stb stbVar, int i2, int i3, int i4) {
        super(context, i, false, null, stbVar);
        this.Ud = jzbVar;
        this.Rd = i2;
        this.Sd = i3;
        this.Td = i4;
        this.Pd = new Path();
        this.Qd = new Paint(1);
    }

    @Override // ld2
    public final void j1(Canvas canvas) {
        this.V4 = 0;
        this.W4 = this.T4.size() - 1;
        super.j1(canvas);
    }

    @Override // ld2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int e2 = e2(this.Rd);
        float X1 = X1(e2);
        float W1 = W1(e2);
        RectF rectF = ol.P;
        rectF.set(getPollButtonsLeft(), X1, getPollButtonsRight(), W1);
        this.Pd.rewind();
        this.Pd.addRoundRect(rectF, ol.M(8.0f), ol.M(8.0f), Path.Direction.CW);
        Paint paint = this.Qd;
        paint.setColor(0);
        paint.setShadowLayer(ol.M(2.0f), 0.0f, ol.M(0.66f), xtb.p1(this.Ud.y * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, ol.M(8.0f), ol.M(8.0f), paint);
        canvas.clipPath(this.Pd);
        d1(canvas);
        canvas.restore();
    }

    @Override // ld2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Sd, this.Td);
    }

    @Override // ld2, android.view.View
    public final void setPressed(boolean z) {
    }
}
