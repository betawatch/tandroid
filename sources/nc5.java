// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nc5 extends TextView {
    public final RectF a;
    public final /* synthetic */ xe5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc5(xe5 xe5Var, Context context) {
        super(context);
        this.b = xe5Var;
        this.a = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, am.M(12.0f), am.M(12.0f), this.b.V2);
        super.onDraw(canvas);
    }
}
