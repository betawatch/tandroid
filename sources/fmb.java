// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fmb extends ev7 {
    public final /* synthetic */ gmb z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fmb(gmb gmbVar, Context context) {
        super(13, null, context);
        this.z0 = gmbVar;
    }

    @Override // ev7, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = wtb.w0(null, wtb.j5, false);
        gmb gmbVar = this.z0;
        Paint paint = gmbVar.e;
        if (w0 != gmbVar.a) {
            gmbVar.a = w0;
            setTextColor(w0);
        }
        super.onDraw(canvas);
        float M = ol.M(31.0f);
        paint.setColor(wtb.w0(null, wtb.h7, false));
        canvas.drawLine(ol.M(2.0f), M, getMeasuredWidth() - ol.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - ol.M(31.0f);
        canvas.drawLine(ol.M(2.0f), measuredHeight, getMeasuredWidth() - ol.M(2.0f), measuredHeight, paint);
    }
}
