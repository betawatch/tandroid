// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kjb extends ns7 {
    public final /* synthetic */ ljb z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kjb(ljb ljbVar, Context context) {
        super(13, null, context);
        this.z0 = ljbVar;
    }

    @Override // ns7, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = brb.w0(null, brb.j5, false);
        ljb ljbVar = this.z0;
        Paint paint = ljbVar.e;
        if (w0 != ljbVar.a) {
            ljbVar.a = w0;
            setTextColor(w0);
        }
        super.onDraw(canvas);
        float L = hm.L(31.0f);
        paint.setColor(brb.w0(null, brb.h7, false));
        canvas.drawLine(hm.L(2.0f), L, getMeasuredWidth() - hm.L(2.0f), L, paint);
        float measuredHeight = getMeasuredHeight() - hm.L(31.0f);
        canvas.drawLine(hm.L(2.0f), measuredHeight, getMeasuredWidth() - hm.L(2.0f), measuredHeight, paint);
    }
}
