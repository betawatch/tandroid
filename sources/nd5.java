// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nd5 extends TextView {
    public final RectF a;
    public final /* synthetic */ xf5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd5(xf5 xf5Var, Context context) {
        super(context);
        this.b = xf5Var;
        this.a = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), this.b.V2);
        super.onDraw(canvas);
    }
}
