// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oj7 extends vb2 {
    public final /* synthetic */ sj7 E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj7(sj7 sj7Var, Context context) {
        super(context, null, false, null);
        this.E0 = sj7Var;
    }

    @Override // vb2, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        sj7 sj7Var = this.E0;
        sj7Var.a0.h0(sj7Var.f0.getAvatarImageView().getX(), sj7Var.f0.getAvatarImageView().getY(), sj7Var.f0.getAvatarImageView().getWidth(), sj7Var.f0.getAvatarImageView().getHeight());
        if (sj7Var.c0) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, sj7Var.a0.q(), sj7Var.a0.r());
            sj7Var.a0.g(canvas);
            canvas.restore();
        }
        if (sj7Var.b0) {
            int q = (int) (sj7Var.a0.q() - (fqd.R0.getIntrinsicWidth() / 2));
            int r = (int) (sj7Var.a0.r() - (fqd.R0.getIntrinsicHeight() / 2));
            Drawable drawable = fqd.R0;
            drawable.setBounds(q, r, drawable.getIntrinsicWidth() + q, fqd.R0.getIntrinsicHeight() + r);
            fqd.R0.draw(canvas);
        }
    }

    @Override // vb2, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E0.a0.H();
    }

    @Override // vb2, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E0.a0.J();
    }
}
