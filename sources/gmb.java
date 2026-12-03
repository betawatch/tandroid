// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class gmb extends fv7 {
    public final /* synthetic */ hmb z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gmb(hmb hmbVar, Context context) {
        super(13, null, context);
        this.z0 = hmbVar;
    }

    @Override // fv7, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = wtb.w0(null, wtb.j5, false);
        hmb hmbVar = this.z0;
        Paint paint = hmbVar.e;
        if (w0 != hmbVar.a) {
            hmbVar.a = w0;
            setTextColor(w0);
        }
        super.onDraw(canvas);
        float M = pl.M(31.0f);
        paint.setColor(wtb.w0(null, wtb.h7, false));
        canvas.drawLine(pl.M(2.0f), M, getMeasuredWidth() - pl.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - pl.M(31.0f);
        canvas.drawLine(pl.M(2.0f), measuredHeight, getMeasuredWidth() - pl.M(2.0f), measuredHeight, paint);
    }
}
