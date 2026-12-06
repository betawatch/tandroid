// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pb7 extends y92 {
    public final /* synthetic */ tb7 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb7(tb7 tb7Var, Context context) {
        super(context, null, false, null);
        this.B0 = tb7Var;
    }

    @Override // y92, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        tb7 tb7Var = this.B0;
        tb7Var.X.i0(tb7Var.c0.getAvatarImageView().getX(), tb7Var.c0.getAvatarImageView().getY(), tb7Var.c0.getAvatarImageView().getWidth(), tb7Var.c0.getAvatarImageView().getHeight());
        if (tb7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, tb7Var.X.r(), tb7Var.X.s());
            tb7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (tb7Var.Y) {
            int r = (int) (tb7Var.X.r() - (svb.T0.getIntrinsicWidth() / 2));
            int s = (int) (tb7Var.X.s() - (svb.T0.getIntrinsicHeight() / 2));
            Drawable drawable = svb.T0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, svb.T0.getIntrinsicHeight() + s);
            svb.T0.draw(canvas);
        }
    }

    @Override // y92, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0.X.I();
    }

    @Override // y92, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B0.X.K();
    }
}
