// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class r54 extends cg0 {
    public final /* synthetic */ s54 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r54(s54 s54Var, Context context) {
        super(context);
        this.K = s54Var;
    }

    @Override // cg0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        s54 s54Var = this.K;
        u54 u54Var = s54Var.d;
        boolean z = s54Var.c;
        if (z) {
            return;
        }
        if (!zz6.e0(u54Var.g1).y0[z ? 1 : 0].contains(Long.valueOf(((juc) getTag()).set.id)) || u54Var.w1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - nm.M(8.0f), nm.M(14.0f), nm.M(3.0f), u54Var.w1);
    }
}
