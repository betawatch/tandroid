// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ki7 extends j4b {
    public final Paint R0;
    public final /* synthetic */ bqd S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki7(Context context, bqd bqdVar) {
        super(context);
        this.S0 = bqdVar;
        this.R0 = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0 = fqd.u0(fqd.E5, this.S0);
        Paint paint = this.R0;
        paint.setColor(u0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - (getTextWidth() / 2.0f)) - an.M(8.0f), height, paint);
        canvas.drawLine((getTextWidth() / 2.0f) + (getWidth() / 2.0f) + an.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
