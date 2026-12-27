// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ej5 extends TextView {
    public final RectF a;
    public final /* synthetic */ pl5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej5(pl5 pl5Var, Context context) {
        super(context);
        this.b = pl5Var;
        this.a = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, an.M(12.0f), an.M(12.0f), this.b.Y2);
        super.onDraw(canvas);
    }
}
