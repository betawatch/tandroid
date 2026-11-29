// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s85 extends TextView {
    public final RectF a;
    public final /* synthetic */ db5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s85(db5 db5Var, Context context) {
        super(context);
        this.b = db5Var;
        this.a = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, hm.L(12.0f), hm.L(12.0f), this.b.Z2);
        super.onDraw(canvas);
    }
}
