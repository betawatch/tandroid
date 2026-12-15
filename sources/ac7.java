// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ac7 extends sva {
    public final Paint O0;
    public final /* synthetic */ rxb P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac7(Context context, rxb rxbVar) {
        super(context);
        this.P0 = rxbVar;
        this.O0 = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0 = vxb.u0(vxb.E5, this.P0);
        Paint paint = this.O0;
        paint.setColor(u0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - (getTextWidth() / 2.0f)) - bm.M(8.0f), height, paint);
        canvas.drawLine((getTextWidth() / 2.0f) + (getWidth() / 2.0f) + bm.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
