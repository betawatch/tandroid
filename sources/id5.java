// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class id5 extends TextView {
    public final RectF a;
    public final /* synthetic */ sf5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id5(sf5 sf5Var, Context context) {
        super(context);
        this.b = sf5Var;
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
