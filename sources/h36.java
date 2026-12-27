// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h36 extends vg0 {
    public final /* synthetic */ Paint K;
    public final /* synthetic */ s L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h36(s sVar, Context context, Paint paint) {
        super(context);
        this.L = sVar;
        this.K = paint;
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        s sVar = this.L;
        if (sVar.r0) {
            float min = sVar.Y1 != null ? 0.0f : Math.min(getWidth(), getHeight()) * 0.5f;
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawRoundRect(rectF, min, min, this.K);
        }
    }
}
