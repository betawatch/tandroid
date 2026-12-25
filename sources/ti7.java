// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ti7 extends q4b {
    public final Paint R0;
    public final /* synthetic */ z6c S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti7(Context context, z6c z6cVar) {
        super(context);
        this.S0 = z6cVar;
        this.R0 = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0 = d7c.u0(d7c.E5, this.S0);
        Paint paint = this.R0;
        paint.setColor(u0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - (getTextWidth() / 2.0f)) - cn.M(8.0f), height, paint);
        canvas.drawLine((getTextWidth() / 2.0f) + (getWidth() / 2.0f) + cn.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
