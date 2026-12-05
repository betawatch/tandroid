// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class aa1 extends TextView {
    public final Paint a;
    public final /* synthetic */ hvb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa1(Context context, hvb hvbVar) {
        super(context);
        this.b = hvbVar;
        this.a = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int p1 = lvb.p1(0.8f, lvb.v0(lvb.z6, this.b));
        Paint paint = this.a;
        paint.setColor(p1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        Layout layout = getLayout();
        int i = 0;
        for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
            i = Math.max(i, (int) layout.getLineWidth(i2));
        }
        float f = i / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f) - pl.M(8.0f), height, paint);
        canvas.drawLine((getWidth() / 2.0f) + f + pl.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
