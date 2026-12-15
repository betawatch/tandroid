// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hd7 extends aa2 {
    public final /* synthetic */ ld7 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd7(ld7 ld7Var, Context context) {
        super(context, null, false, null);
        this.B0 = ld7Var;
    }

    @Override // aa2, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ld7 ld7Var = this.B0;
        ld7Var.X.i0(ld7Var.c0.getAvatarImageView().getX(), ld7Var.c0.getAvatarImageView().getY(), ld7Var.c0.getAvatarImageView().getWidth(), ld7Var.c0.getAvatarImageView().getHeight());
        if (ld7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, ld7Var.X.r(), ld7Var.X.s());
            ld7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (ld7Var.Y) {
            int r = (int) (ld7Var.X.r() - (cyb.R0.getIntrinsicWidth() / 2));
            int s = (int) (ld7Var.X.s() - (cyb.R0.getIntrinsicHeight() / 2));
            Drawable drawable = cyb.R0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, cyb.R0.getIntrinsicHeight() + s);
            cyb.R0.draw(canvas);
        }
    }

    @Override // aa2, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0.X.I();
    }

    @Override // aa2, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B0.X.K();
    }
}
