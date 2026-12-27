// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mxd extends wf2 {
    private final Path Ke;
    public final Paint Le;
    public final /* synthetic */ int Me;
    public final /* synthetic */ int Ne;
    public final /* synthetic */ int Oe;
    public final /* synthetic */ nxd Pe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mxd(nxd nxdVar, Context context, int i, krd krdVar, int i2, int i3, int i4) {
        super(context, i, false, null, krdVar);
        this.Pe = nxdVar;
        this.Me = i2;
        this.Ne = i3;
        this.Oe = i4;
        this.Ke = new Path();
        this.Le = new Paint(1);
    }

    @Override // wf2
    public final void l1(Canvas canvas) {
        this.Y4 = 0;
        this.Z4 = this.W4.size() - 1;
        super.l1(canvas);
    }

    @Override // wf2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int j2 = j2(this.Me);
        float b2 = b2(j2);
        float a2 = a2(j2);
        RectF rectF = an.P;
        rectF.set(getPollButtonsLeft(), b2, getPollButtonsRight(), a2);
        this.Ke.rewind();
        this.Ke.addRoundRect(rectF, an.M(8.0f), an.M(8.0f), Path.Direction.CW);
        Paint paint = this.Le;
        paint.setColor(0);
        paint.setShadowLayer(an.M(2.0f), 0.0f, an.M(0.66f), ord.q1(this.Pe.y * 0.2f, -16777216));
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
