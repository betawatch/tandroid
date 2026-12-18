// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class syb extends s48 {
    public final /* synthetic */ tyb C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public syb(tyb tybVar, Context context) {
        super(13, null, context);
        this.C0 = tybVar;
    }

    @Override // s48, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = j6c.v0(null, j6c.d5, false);
        tyb tybVar = this.C0;
        Paint paint = tybVar.e;
        if (v0 != tybVar.a) {
            tybVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = cm.M(31.0f);
        paint.setColor(j6c.v0(null, j6c.b7, false));
        canvas.drawLine(cm.M(2.0f), M, getMeasuredWidth() - cm.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - cm.M(31.0f);
        canvas.drawLine(cm.M(2.0f), measuredHeight, getMeasuredWidth() - cm.M(2.0f), measuredHeight, paint);
    }
}
