// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ji4 extends ao {
    public final Paint s;
    public final /* synthetic */ ki4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji4(ki4 ki4Var, Context context) {
        super(context, false, true, true);
        this.w = ki4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ki4 ki4Var = this.w;
        int a = ki4Var.x.a(ki4Var.w, false);
        setTextColor(a);
        int r1 = svb.r1(svb.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(r1);
        RectF rectF = ul.P;
        rectF.set((getWidth() - getDrawable().c()) - ul.O(9.32f), (getHeight() - ul.O(14.66f)) / 2.0f, getWidth(), (ul.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
