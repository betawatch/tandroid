// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f49 extends wub {
    public final u9b b0;
    public final int c0;
    public final gl8 d0;

    public f49(Context context, int i, k09 k09Var) {
        super(context, k09Var);
        this.b0 = new u9b(1, 15);
        this.d0 = new gl8(this, (byte) 28);
        this.c0 = i == 1 ? cyb.Ok : cyb.vk;
    }

    @Override // wub, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean e = ye6.e(131072);
        gl8 gl8Var = this.d0;
        if (e) {
            u9b u9bVar = this.b0;
            u9bVar.d();
            u9bVar.a(canvas, cyb.v0(null, this.c0, false));
            tj2.d().a(15, gl8Var);
        } else {
            tj2.d().g(gl8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override // wub, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tj2.d().g(this.d0);
    }

    @Override // wub, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        gb9 gb9Var = this.e;
        float width = (gb9Var.getWidth() / 2.0f) + gb9Var.getX();
        float height = ((gb9Var.getHeight() / 2.0f) + (gb9Var.getY() + gb9Var.getPaddingTop())) - bm.M(3.0f);
        RectF rectF = bm.P;
        rectF.set(width - bm.M(16.0f), height - bm.M(16.0f), width + bm.M(16.0f), height + bm.M(16.0f));
        this.b0.g(rectF);
    }
}
