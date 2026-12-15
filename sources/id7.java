// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class id7 extends aa2 {
    public final /* synthetic */ md7 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id7(md7 md7Var, Context context) {
        super(context, null, false, null);
        this.B0 = md7Var;
    }

    @Override // aa2, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        md7 md7Var = this.B0;
        md7Var.X.i0(md7Var.c0.getAvatarImageView().getX(), md7Var.c0.getAvatarImageView().getY(), md7Var.c0.getAvatarImageView().getWidth(), md7Var.c0.getAvatarImageView().getHeight());
        if (md7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, md7Var.X.r(), md7Var.X.s());
            md7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (md7Var.Y) {
            int r = (int) (md7Var.X.r() - (eyb.R0.getIntrinsicWidth() / 2));
            int s = (int) (md7Var.X.s() - (eyb.R0.getIntrinsicHeight() / 2));
            Drawable drawable = eyb.R0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, eyb.R0.getIntrinsicHeight() + s);
            eyb.R0.draw(canvas);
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
