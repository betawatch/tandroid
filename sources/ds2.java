// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ds2 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final RectF d;
    public final /* synthetic */ h8c e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds2(Context context, h8c h8cVar) {
        super(context);
        this.e = h8cVar;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.d = new RectF();
        paint2.setColor(-1);
        paint.setColor(l8c.u0(l8c.X5, h8cVar));
        paint3.setColor(l8c.u0(l8c.fk, h8cVar));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = l8c.X5;
        h8c h8cVar = this.e;
        int u0 = l8c.u0(i, h8cVar);
        Paint paint = this.a;
        paint.setColor(u0);
        int u02 = l8c.u0(l8c.fk, h8cVar);
        Paint paint2 = this.c;
        paint2.setColor(u02);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint);
        rectF.inset(cn.M(1.33f), cn.M(1.33f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint2);
        rectF.inset(cn.O(4.67f), cn.O(9.066f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.b);
    }
}
