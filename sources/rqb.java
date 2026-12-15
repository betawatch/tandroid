// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rqb extends ry7 {
    public final /* synthetic */ sqb z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rqb(sqb sqbVar, Context context) {
        super(13, null, context);
        this.z0 = sqbVar;
    }

    @Override // ry7, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = gyb.v0(null, gyb.d5, false);
        sqb sqbVar = this.z0;
        Paint paint = sqbVar.e;
        if (v0 != sqbVar.a) {
            sqbVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = bm.M(31.0f);
        paint.setColor(gyb.v0(null, gyb.b7, false));
        canvas.drawLine(bm.M(2.0f), M, getMeasuredWidth() - bm.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - bm.M(31.0f);
        canvas.drawLine(bm.M(2.0f), measuredHeight, getMeasuredWidth() - bm.M(2.0f), measuredHeight, paint);
    }
}
