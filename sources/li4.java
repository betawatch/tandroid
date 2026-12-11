// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class li4 extends io {
    public final Paint s;
    public final /* synthetic */ mi4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li4(mi4 mi4Var, Context context) {
        super(context, false, true, true);
        this.w = mi4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        mi4 mi4Var = this.w;
        int a = mi4Var.x.a(mi4Var.w, false);
        setTextColor(a);
        int r1 = jwb.r1(jwb.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(r1);
        RectF rectF = am.P;
        rectF.set((getWidth() - getDrawable().c()) - am.O(9.32f), (getHeight() - am.O(14.66f)) / 2.0f, getWidth(), (am.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, am.M(4.0f), am.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
