// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class j26 extends xf0 {
    public final /* synthetic */ Paint K;
    public final /* synthetic */ s L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j26(s sVar, Context context, Paint paint) {
        super(context);
        this.L = sVar;
        this.K = paint;
    }

    @Override // xf0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        s sVar = this.L;
        if (sVar.r0) {
            float min = sVar.V1 != null ? 0.0f : Math.min(getWidth(), getHeight()) * 0.5f;
            RectF rectF = cm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawRoundRect(rectF, min, min, this.K);
        }
    }
}
