// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o0f extends nb2 {
    private final Path Ye;
    public final Paint Ze;
    public final /* synthetic */ int af;
    public final /* synthetic */ int bf;
    public final /* synthetic */ int cf;
    public final /* synthetic */ p0f df;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0f(p0f p0fVar, Context context, int i, ave aveVar, int i2, int i3, int i4) {
        super(context, i, false, null, aveVar);
        this.df = p0fVar;
        this.af = i2;
        this.bf = i3;
        this.cf = i4;
        this.Ye = new Path();
        this.Ze = new Paint(1);
    }

    @Override // nb2
    public final void l1(Canvas canvas) {
        this.Y4 = 0;
        this.Z4 = this.W4.size() - 1;
        super.l1(canvas);
    }

    @Override // nb2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int l2 = l2(this.af);
        float d2 = d2(l2);
        float c2 = c2(l2);
        RectF rectF = pm.P;
        rectF.set(getPollButtonsLeft(), d2, getPollButtonsRight(), c2);
        this.Ye.rewind();
        this.Ye.addRoundRect(rectF, pm.M(8.0f), pm.M(8.0f), Path.Direction.CW);
        Paint paint = this.Ze;
        paint.setColor(0);
        paint.setShadowLayer(pm.M(2.0f), 0.0f, pm.M(0.66f), eve.q1(this.df.y * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, pm.M(8.0f), pm.M(8.0f), paint);
        canvas.clipPath(this.Ye);
        f1(canvas);
        canvas.restore();
    }

    @Override // nb2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.bf, this.cf);
    }

    @Override // nb2, android.view.View
    public final void setPressed(boolean z) {
    }
}
