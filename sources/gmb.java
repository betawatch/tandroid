// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        int w0 = xtb.w0(null, xtb.j5, false);
        hmb hmbVar = this.z0;
        Paint paint = hmbVar.e;
        if (w0 != hmbVar.a) {
            hmbVar.a = w0;
            setTextColor(w0);
        }
        super.onDraw(canvas);
        float M = ol.M(31.0f);
        paint.setColor(xtb.w0(null, xtb.h7, false));
        canvas.drawLine(ol.M(2.0f), M, getMeasuredWidth() - ol.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - ol.M(31.0f);
        canvas.drawLine(ol.M(2.0f), measuredHeight, getMeasuredWidth() - ol.M(2.0f), measuredHeight, paint);
    }
}
