// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fa7 extends g92 {
    public final /* synthetic */ ja7 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa7(ja7 ja7Var, Context context) {
        super(context, null, false, null);
        this.B0 = ja7Var;
    }

    @Override // g92, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ja7 ja7Var = this.B0;
        ja7Var.X.i0(ja7Var.c0.getAvatarImageView().getX(), ja7Var.c0.getAvatarImageView().getY(), ja7Var.c0.getAvatarImageView().getWidth(), ja7Var.c0.getAvatarImageView().getHeight());
        if (ja7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, ja7Var.X.r(), ja7Var.X.s());
            ja7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (ja7Var.Y) {
            int r = (int) (ja7Var.X.r() - (ctb.T0.getIntrinsicWidth() / 2));
            int s = (int) (ja7Var.X.s() - (ctb.T0.getIntrinsicHeight() / 2));
            Drawable drawable = ctb.T0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, ctb.T0.getIntrinsicHeight() + s);
            ctb.T0.draw(canvas);
        }
    }

    @Override // g92, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0.X.I();
    }

    @Override // g92, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B0.X.K();
    }
}
