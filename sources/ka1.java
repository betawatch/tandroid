// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ka1 extends TextView {
    public final Paint a;
    public final /* synthetic */ ewb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka1(Context context, ewb ewbVar) {
        super(context);
        this.b = ewbVar;
        this.a = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int r1 = jwb.r1(0.8f, jwb.w0(jwb.z6, this.b));
        Paint paint = this.a;
        paint.setColor(r1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        Layout layout = getLayout();
        int i = 0;
        for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
            i = Math.max(i, (int) layout.getLineWidth(i2));
        }
        float f = i / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f) - am.M(8.0f), height, paint);
        canvas.drawLine((getWidth() / 2.0f) + f + am.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
