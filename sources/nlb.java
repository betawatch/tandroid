// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
