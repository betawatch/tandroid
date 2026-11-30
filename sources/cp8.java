// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cp8 extends rp8 {
    public final /* synthetic */ dp8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cp8(dp8 dp8Var, Context context) {
        super(context);
        this.O = dp8Var;
    }

    @Override // rp8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ep8 ep8Var = this.O.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = hl.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            ep8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, ep8Var.n.P);
            canvas.drawRoundRect(rectF, hl.M(6.0f), hl.M(6.0f), ep8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}
