// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sa5 extends TextView {
    public final RectF a;
    public final /* synthetic */ dd5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa5(dd5 dd5Var, Context context) {
        super(context);
        this.b = dd5Var;
        this.a = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, ol.M(12.0f), ol.M(12.0f), this.b.V2);
        super.onDraw(canvas);
    }
}
