// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class mb6 extends LinearLayout {
    public s3b a;
    Path b;
    public final /* synthetic */ qb6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb6(qb6 qb6Var, Context context) {
        super(context);
        this.c = qb6Var;
        this.b = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = hl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, hl.M(13.0f), hl.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            s3b s3bVar = this.a;
            if (s3bVar == null) {
                s3bVar = new s3b(1, lq7.Y3);
                this.a = s3bVar;
            }
            s3bVar.f(0, 0, getWidth(), getHeight());
            s3b s3bVar2 = this.a;
            s3bVar2.h = 30.0f;
            s3bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
