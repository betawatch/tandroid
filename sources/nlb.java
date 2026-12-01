// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class nlb extends pu7 {
    public final /* synthetic */ olb z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nlb(olb olbVar, Context context) {
        super(13, null, context);
        this.z0 = olbVar;
    }

    @Override // pu7, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = etb.w0(null, etb.j5, false);
        olb olbVar = this.z0;
        Paint paint = olbVar.e;
        if (w0 != olbVar.a) {
            olbVar.a = w0;
            setTextColor(w0);
        }
        super.onDraw(canvas);
        float M = gl.M(31.0f);
        paint.setColor(etb.w0(null, etb.h7, false));
        canvas.drawLine(gl.M(2.0f), M, getMeasuredWidth() - gl.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - gl.M(31.0f);
        canvas.drawLine(gl.M(2.0f), measuredHeight, getMeasuredWidth() - gl.M(2.0f), measuredHeight, paint);
    }
}
