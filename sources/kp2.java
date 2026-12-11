// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kp2 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final RectF d;
    public final /* synthetic */ ewb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp2(Context context, ewb ewbVar) {
        super(context);
        this.e = ewbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.d = new RectF();
        paint2.setColor(-1);
        paint.setColor(jwb.w0(jwb.d6, ewbVar));
        paint3.setColor(jwb.w0(jwb.lk, ewbVar));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = jwb.d6;
        ewb ewbVar = this.e;
        int w0 = jwb.w0(i, ewbVar);
        Paint paint = this.a;
        paint.setColor(w0);
        int w02 = jwb.w0(jwb.lk, ewbVar);
        Paint paint2 = this.c;
        paint2.setColor(w02);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint);
        rectF.inset(am.M(1.33f), am.M(1.33f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, paint2);
        rectF.inset(am.O(4.67f), am.O(9.066f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.b);
    }
}
