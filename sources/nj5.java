// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nj5 extends TextView {
    public final RectF a;
    public final /* synthetic */ yl5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj5(yl5 yl5Var, Context context) {
        super(context);
        this.b = yl5Var;
        this.a = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), this.b.Y2);
        super.onDraw(canvas);
    }
}
