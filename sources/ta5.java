// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ta5 extends TextView {
    public final RectF a;
    public final /* synthetic */ ed5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta5(ed5 ed5Var, Context context) {
        super(context);
        this.b = ed5Var;
        this.a = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, ol.M(12.0f), ol.M(12.0f), this.b.V2);
        super.onDraw(canvas);
    }
}
