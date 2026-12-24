// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class iec extends eg2 {
    private final Path Ke;
    public final Paint Le;
    public final /* synthetic */ int Me;
    public final /* synthetic */ int Ne;
    public final /* synthetic */ int Oe;
    public final /* synthetic */ kec Pe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iec(kec kecVar, Context context, int i, h8c h8cVar, int i2, int i3, int i4) {
        super(context, i, false, null, h8cVar);
        this.Pe = kecVar;
        this.Me = i2;
        this.Ne = i3;
        this.Oe = i4;
        this.Ke = new Path();
        this.Le = new Paint(1);
    }

    @Override // eg2
    public final void k1(Canvas canvas) {
        this.Y4 = 0;
        this.Z4 = this.W4.size() - 1;
        super.k1(canvas);
    }

    @Override // eg2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int i2 = i2(this.Me);
        float a2 = a2(i2);
        float Z1 = Z1(i2);
        RectF rectF = cn.P;
        rectF.set(getPollButtonsLeft(), a2, getPollButtonsRight(), Z1);
        this.Ke.rewind();
        this.Ke.addRoundRect(rectF, cn.M(8.0f), cn.M(8.0f), Path.Direction.CW);
        Paint paint = this.Le;
        paint.setColor(0);
        paint.setShadowLayer(cn.M(2.0f), 0.0f, cn.M(0.66f), l8c.q1(this.Pe.y * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, cn.M(8.0f), cn.M(8.0f), paint);
        canvas.clipPath(this.Ke);
        e1(canvas);
        canvas.restore();
    }

    @Override // eg2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Ne, this.Oe);
    }

    @Override // eg2, android.view.View
    public final void setPressed(boolean z) {
    }
}
