// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gb7 extends kua {
    public final Paint O0;
    public final /* synthetic */ ewb P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb7(Context context, ewb ewbVar) {
        super(context);
        this.P0 = ewbVar;
        this.O0 = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int w0 = jwb.w0(jwb.K5, this.P0);
        Paint paint = this.O0;
        paint.setColor(w0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - (getTextWidth() / 2.0f)) - am.M(8.0f), height, paint);
        canvas.drawLine((getTextWidth() / 2.0f) + (getWidth() / 2.0f) + am.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
