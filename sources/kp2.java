// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kp2 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final RectF d;
    public final /* synthetic */ iwb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp2(Context context, iwb iwbVar) {
        super(context);
        this.e = iwbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.d = new RectF();
        paint2.setColor(-1);
        paint.setColor(nwb.w0(nwb.d6, iwbVar));
        paint3.setColor(nwb.w0(nwb.lk, iwbVar));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = nwb.d6;
        iwb iwbVar = this.e;
        int w0 = nwb.w0(i, iwbVar);
        Paint paint = this.a;
        paint.setColor(w0);
        int w02 = nwb.w0(nwb.lk, iwbVar);
        Paint paint2 = this.c;
        paint2.setColor(w02);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint);
        rectF.inset(bm.M(1.33f), bm.M(1.33f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint2);
        rectF.inset(bm.O(4.67f), bm.O(9.066f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.b);
    }
}
