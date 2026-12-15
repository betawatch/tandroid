// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class lqb extends oy7 {
    public final /* synthetic */ mqb z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lqb(mqb mqbVar, Context context) {
        super(13, null, context);
        this.z0 = mqbVar;
    }

    @Override // oy7, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = cyb.v0(null, cyb.d5, false);
        mqb mqbVar = this.z0;
        Paint paint = mqbVar.e;
        if (v0 != mqbVar.a) {
            mqbVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = bm.M(31.0f);
        paint.setColor(cyb.v0(null, cyb.b7, false));
        canvas.drawLine(bm.M(2.0f), M, getMeasuredWidth() - bm.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - bm.M(31.0f);
        canvas.drawLine(bm.M(2.0f), measuredHeight, getMeasuredWidth() - bm.M(2.0f), measuredHeight, paint);
    }
}
