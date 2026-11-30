// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ajb extends cs7 {
    public final /* synthetic */ bjb z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajb(bjb bjbVar, Context context) {
        super(13, null, context);
        this.z0 = bjbVar;
    }

    @Override // cs7, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = pqb.w0(null, pqb.j5, false);
        bjb bjbVar = this.z0;
        Paint paint = bjbVar.e;
        if (w0 != bjbVar.a) {
            bjbVar.a = w0;
            setTextColor(w0);
        }
        super.onDraw(canvas);
        float M = gl.M(31.0f);
        paint.setColor(pqb.w0(null, pqb.h7, false));
        canvas.drawLine(gl.M(2.0f), M, getMeasuredWidth() - gl.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - gl.M(31.0f);
        canvas.drawLine(gl.M(2.0f), measuredHeight, getMeasuredWidth() - gl.M(2.0f), measuredHeight, paint);
    }
}
