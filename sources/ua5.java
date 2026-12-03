// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ua5 extends TextView {
    public final RectF a;
    public final /* synthetic */ fd5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua5(fd5 fd5Var, Context context) {
        super(context);
        this.b = fd5Var;
        this.a = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), this.b.V2);
        super.onDraw(canvas);
    }
}
