// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class uh4 extends un {
    public final Paint s;
    public final /* synthetic */ vh4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh4(vh4 vh4Var, Context context) {
        super(context, false, true, true);
        this.w = vh4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vh4 vh4Var = this.w;
        int a = vh4Var.x.a(vh4Var.w, false);
        setTextColor(a);
        int p1 = xtb.p1(xtb.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = ol.P;
        rectF.set((getWidth() - getDrawable().c()) - ol.O(9.32f), (getHeight() - ol.O(14.66f)) / 2.0f, getWidth(), (ol.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
