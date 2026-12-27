// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ur2 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final RectF d;
    public final /* synthetic */ bqd e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ur2(Context context, bqd bqdVar) {
        super(context);
        this.e = bqdVar;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.d = new RectF();
        paint2.setColor(-1);
        paint.setColor(fqd.u0(fqd.X5, bqdVar));
        paint3.setColor(fqd.u0(fqd.fk, bqdVar));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = fqd.X5;
        bqd bqdVar = this.e;
        int u0 = fqd.u0(i, bqdVar);
        Paint paint = this.a;
        paint.setColor(u0);
        int u02 = fqd.u0(fqd.fk, bqdVar);
        Paint paint2 = this.c;
        paint2.setColor(u02);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint);
        rectF.inset(an.M(1.33f), an.M(1.33f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint2);
        rectF.inset(an.O(4.67f), an.O(9.066f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.b);
    }
}
