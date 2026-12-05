// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jb7 extends t92 {
    public final /* synthetic */ nb7 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb7(nb7 nb7Var, Context context) {
        super(context, null, false, null);
        this.B0 = nb7Var;
    }

    @Override // t92, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        nb7 nb7Var = this.B0;
        nb7Var.X.i0(nb7Var.c0.getAvatarImageView().getX(), nb7Var.c0.getAvatarImageView().getY(), nb7Var.c0.getAvatarImageView().getWidth(), nb7Var.c0.getAvatarImageView().getHeight());
        if (nb7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, nb7Var.X.r(), nb7Var.X.s());
            nb7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (nb7Var.Y) {
            int r = (int) (nb7Var.X.r() - (lvb.T0.getIntrinsicWidth() / 2));
            int s = (int) (nb7Var.X.s() - (lvb.T0.getIntrinsicHeight() / 2));
            Drawable drawable = lvb.T0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, lvb.T0.getIntrinsicHeight() + s);
            lvb.T0.draw(canvas);
        }
    }

    @Override // t92, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0.X.I();
    }

    @Override // t92, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B0.X.K();
    }
}
