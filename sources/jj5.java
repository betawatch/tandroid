// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jj5 extends TextView {
    public final RectF a;
    public final /* synthetic */ ul5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj5(ul5 ul5Var, Context context) {
        super(context);
        this.b = ul5Var;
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
