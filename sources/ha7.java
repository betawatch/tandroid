// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ha7 extends gta {
    public final Paint O0;
    public final /* synthetic */ hvb P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha7(Context context, hvb hvbVar) {
        super(context);
        this.P0 = hvbVar;
        this.O0 = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int v0 = lvb.v0(lvb.K5, this.P0);
        Paint paint = this.O0;
        paint.setColor(v0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - (getTextWidth() / 2.0f)) - pl.M(8.0f), height, paint);
        canvas.drawLine((getTextWidth() / 2.0f) + (getWidth() / 2.0f) + pl.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
