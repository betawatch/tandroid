// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class noe extends od2 {
    private final Path Ke;
    public final Paint Le;
    public final /* synthetic */ int Me;
    public final /* synthetic */ int Ne;
    public final /* synthetic */ int Oe;
    public final /* synthetic */ ooe Pe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public noe(ooe ooeVar, Context context, int i, wie wieVar, int i2, int i3, int i4) {
        super(context, i, false, null, wieVar);
        this.Pe = ooeVar;
        this.Me = i2;
        this.Ne = i3;
        this.Oe = i4;
        this.Ke = new Path();
        this.Le = new Paint(1);
    }

    @Override // od2
    public final void l1(Canvas canvas) {
        this.Y4 = 0;
        this.Z4 = this.W4.size() - 1;
        super.l1(canvas);
    }

    @Override // od2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int j2 = j2(this.Me);
        float b2 = b2(j2);
        float a2 = a2(j2);
        RectF rectF = nm.P;
        rectF.set(getPollButtonsLeft(), b2, getPollButtonsRight(), a2);
        this.Ke.rewind();
        this.Ke.addRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), Path.Direction.CW);
        Paint paint = this.Le;
        paint.setColor(0);
        paint.setShadowLayer(nm.M(2.0f), 0.0f, nm.M(0.66f), aje.q1(this.Pe.y * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), paint);
        canvas.clipPath(this.Ke);
        f1(canvas);
        canvas.restore();
    }

    @Override // od2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Ne, this.Oe);
    }

    @Override // od2, android.view.View
    public final void setPressed(boolean z) {
    }
}
