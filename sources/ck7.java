// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ck7 extends wb2 {
    public final /* synthetic */ gk7 E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck7(gk7 gk7Var, Context context) {
        super(context, null, false, null);
        this.E0 = gk7Var;
    }

    @Override // wb2, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        gk7 gk7Var = this.E0;
        gk7Var.a0.h0(gk7Var.f0.getAvatarImageView().getX(), gk7Var.f0.getAvatarImageView().getY(), gk7Var.f0.getAvatarImageView().getWidth(), gk7Var.f0.getAvatarImageView().getHeight());
        if (gk7Var.c0) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, gk7Var.a0.q(), gk7Var.a0.r());
            gk7Var.a0.g(canvas);
            canvas.restore();
        }
        if (gk7Var.b0) {
            int q = (int) (gk7Var.a0.q() - (ord.R0.getIntrinsicWidth() / 2));
            int r = (int) (gk7Var.a0.r() - (ord.R0.getIntrinsicHeight() / 2));
            Drawable drawable = ord.R0;
            drawable.setBounds(q, r, drawable.getIntrinsicWidth() + q, ord.R0.getIntrinsicHeight() + r);
            ord.R0.draw(canvas);
        }
    }

    @Override // wb2, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E0.a0.H();
    }

    @Override // wb2, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E0.a0.J();
    }
}
