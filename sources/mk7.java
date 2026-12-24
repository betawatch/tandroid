// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mk7 extends ec2 {
    public final /* synthetic */ qk7 E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk7(qk7 qk7Var, Context context) {
        super(context, null, false, null);
        this.E0 = qk7Var;
    }

    @Override // ec2, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        qk7 qk7Var = this.E0;
        qk7Var.a0.h0(qk7Var.f0.getAvatarImageView().getX(), qk7Var.f0.getAvatarImageView().getY(), qk7Var.f0.getAvatarImageView().getWidth(), qk7Var.f0.getAvatarImageView().getHeight());
        if (qk7Var.c0) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, qk7Var.a0.q(), qk7Var.a0.r());
            qk7Var.a0.g(canvas);
            canvas.restore();
        }
        if (qk7Var.b0) {
            int q = (int) (qk7Var.a0.q() - (l8c.R0.getIntrinsicWidth() / 2));
            int r = (int) (qk7Var.a0.r() - (l8c.R0.getIntrinsicHeight() / 2));
            Drawable drawable = l8c.R0;
            drawable.setBounds(q, r, drawable.getIntrinsicWidth() + q, l8c.R0.getIntrinsicHeight() + r);
            l8c.R0.draw(canvas);
        }
    }

    @Override // ec2, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E0.a0.H();
    }

    @Override // ec2, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E0.a0.J();
    }
}
