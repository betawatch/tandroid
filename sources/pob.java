// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pob extends wy7 {
    public final /* synthetic */ qob C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pob(qob qobVar, Context context) {
        super(13, null, context);
        this.C0 = qobVar;
    }

    @Override // wy7, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = aje.v0(null, aje.d5, false);
        qob qobVar = this.C0;
        Paint paint = qobVar.e;
        if (v0 != qobVar.a) {
            qobVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = nm.M(31.0f);
        paint.setColor(aje.v0(null, aje.b7, false));
        canvas.drawLine(nm.M(2.0f), M, getMeasuredWidth() - nm.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - nm.M(31.0f);
        canvas.drawLine(nm.M(2.0f), measuredHeight, getMeasuredWidth() - nm.M(2.0f), measuredHeight, paint);
    }
}
