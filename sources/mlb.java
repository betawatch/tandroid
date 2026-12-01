// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mlb extends ou7 {
    public final /* synthetic */ nlb z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mlb(nlb nlbVar, Context context) {
        super(13, null, context);
        this.z0 = nlbVar;
    }

    @Override // ou7, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = ctb.w0(null, ctb.j5, false);
        nlb nlbVar = this.z0;
        Paint paint = nlbVar.e;
        if (w0 != nlbVar.a) {
            nlbVar.a = w0;
            setTextColor(w0);
        }
        super.onDraw(canvas);
        float M = gl.M(31.0f);
        paint.setColor(ctb.w0(null, ctb.h7, false));
        canvas.drawLine(gl.M(2.0f), M, getMeasuredWidth() - gl.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - gl.M(31.0f);
        canvas.drawLine(gl.M(2.0f), measuredHeight, getMeasuredWidth() - gl.M(2.0f), measuredHeight, paint);
    }
}
