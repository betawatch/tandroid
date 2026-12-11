// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class r1c extends td2 {
    private final Path Yd;
    public final Paint Zd;
    public final /* synthetic */ int ae;
    public final /* synthetic */ int be;
    public final /* synthetic */ int ce;
    public final /* synthetic */ t1c de;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1c(t1c t1cVar, Context context, int i, ewb ewbVar, int i2, int i3, int i4) {
        super(context, i, false, null, ewbVar);
        this.de = t1cVar;
        this.ae = i2;
        this.be = i3;
        this.ce = i4;
        this.Yd = new Path();
        this.Zd = new Paint(1);
    }

    @Override // td2
    public final void k1(Canvas canvas) {
        this.U4 = 0;
        this.V4 = this.S4.size() - 1;
        super.k1(canvas);
    }

    @Override // td2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int g2 = g2(this.ae);
        float Z1 = Z1(g2);
        float Y1 = Y1(g2);
        RectF rectF = am.P;
        rectF.set(getPollButtonsLeft(), Z1, getPollButtonsRight(), Y1);
        this.Yd.rewind();
        this.Yd.addRoundRect(rectF, am.M(8.0f), am.M(8.0f), Path.Direction.CW);
        Paint paint = this.Zd;
        paint.setColor(0);
        paint.setShadowLayer(am.M(2.0f), 0.0f, am.M(0.66f), jwb.r1(this.de.y * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, am.M(8.0f), am.M(8.0f), paint);
        canvas.clipPath(this.Yd);
        e1(canvas);
        canvas.restore();
    }

    @Override // td2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.be, this.ce);
    }

    @Override // td2, android.view.View
    public final void setPressed(boolean z) {
    }
}
