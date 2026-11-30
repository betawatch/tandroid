// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class b91 extends TextView {
    public final Paint a;
    public final /* synthetic */ trb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b91(Context context, trb trbVar) {
        super(context);
        this.b = trbVar;
        this.a = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int p1 = xrb.p1(0.8f, xrb.v0(xrb.z6, this.b));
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
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f) - hl.M(8.0f), height, paint);
        canvas.drawLine((getWidth() / 2.0f) + f + hl.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
