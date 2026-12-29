// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ore extends pd2 {
    private final Path Ye;
    public final Paint Ze;
    public final /* synthetic */ int af;
    public final /* synthetic */ int bf;
    public final /* synthetic */ int cf;
    public final /* synthetic */ pre df;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ore(pre preVar, Context context, int i, ule uleVar, int i2, int i3, int i4) {
        super(context, i, false, null, uleVar);
        this.df = preVar;
        this.af = i2;
        this.bf = i3;
        this.cf = i4;
        this.Ye = new Path();
        this.Ze = new Paint(1);
    }

    @Override // pd2
    public final void l1(Canvas canvas) {
        this.Y4 = 0;
        this.Z4 = this.W4.size() - 1;
        super.l1(canvas);
    }

    @Override // pd2, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        int l2 = l2(this.af);
        float d2 = d2(l2);
        float c2 = c2(l2);
        RectF rectF = nm.P;
        rectF.set(getPollButtonsLeft(), d2, getPollButtonsRight(), c2);
        this.Ye.rewind();
        this.Ye.addRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), Path.Direction.CW);
        Paint paint = this.Ze;
        paint.setColor(0);
        paint.setShadowLayer(nm.M(2.0f), 0.0f, nm.M(0.66f), yle.q1(this.df.y * 0.2f, -16777216));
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
