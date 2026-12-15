// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class uf6 extends LinearLayout {
    public r9b a;
    Path b;
    public final /* synthetic */ yf6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf6(yf6 yf6Var, Context context) {
        super(context);
        this.c = yf6Var;
        this.b = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            r9b r9bVar = this.a;
            if (r9bVar == null) {
                r9bVar = new r9b(1, ov7.Y3);
                this.a = r9bVar;
            }
            r9bVar.f(0, 0, getWidth(), getHeight());
            r9b r9bVar2 = this.a;
            r9bVar2.h = 30.0f;
            r9bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
