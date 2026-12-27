// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cj5 extends TextView {
    public final RectF a;
    public final /* synthetic */ nl5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj5(nl5 nl5Var, Context context) {
        super(context);
        this.b = nl5Var;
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
