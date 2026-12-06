// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ib5 extends TextView {
    public final RectF a;
    public final /* synthetic */ td5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib5(td5 td5Var, Context context) {
        super(context);
        this.b = td5Var;
        this.a = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, ul.M(12.0f), ul.M(12.0f), this.b.V2);
        super.onDraw(canvas);
    }
}
