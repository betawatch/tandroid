// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ap2 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final RectF d;
    public final /* synthetic */ rtb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap2(Context context, rtb rtbVar) {
        super(context);
        this.e = rtbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.d = new RectF();
        paint2.setColor(-1);
        paint.setColor(wtb.v0(wtb.d6, rtbVar));
        paint3.setColor(wtb.v0(wtb.nk, rtbVar));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = wtb.d6;
        rtb rtbVar = this.e;
        int v0 = wtb.v0(i, rtbVar);
        Paint paint = this.a;
        paint.setColor(v0);
        int v02 = wtb.v0(wtb.nk, rtbVar);
        Paint paint2 = this.c;
        paint2.setColor(v02);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint);
        rectF.inset(ol.M(1.33f), ol.M(1.33f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint2);
        rectF.inset(ol.O(4.67f), ol.O(9.066f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.b);
    }
}
