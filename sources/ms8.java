// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ms8 extends bt8 {
    public final /* synthetic */ ns8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms8(ns8 ns8Var, Context context) {
        super(context);
        this.O = ns8Var;
    }

    @Override // bt8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        os8 os8Var = this.O.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = ul.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            os8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, os8Var.n.P);
            canvas.drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), os8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}
