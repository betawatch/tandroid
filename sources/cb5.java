// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class cb5 extends TextView {
    public final RectF a;
    public final /* synthetic */ nd5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb5(nd5 nd5Var, Context context) {
        super(context);
        this.b = nd5Var;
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
