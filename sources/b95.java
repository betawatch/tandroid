// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class b95 extends TextView {
    public final RectF a;
    public final /* synthetic */ lb5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b95(lb5 lb5Var, Context context) {
        super(context);
        this.b = lb5Var;
        this.a = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), this.b.Z2);
        super.onDraw(canvas);
    }
}
