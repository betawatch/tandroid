// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class kd7 extends aa2 {
    public final /* synthetic */ od7 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd7(od7 od7Var, Context context) {
        super(context, null, false, null);
        this.B0 = od7Var;
    }

    @Override // aa2, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        od7 od7Var = this.B0;
        od7Var.X.i0(od7Var.c0.getAvatarImageView().getX(), od7Var.c0.getAvatarImageView().getY(), od7Var.c0.getAvatarImageView().getWidth(), od7Var.c0.getAvatarImageView().getHeight());
        if (od7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, od7Var.X.r(), od7Var.X.s());
            od7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (od7Var.Y) {
            int r = (int) (od7Var.X.r() - (gyb.R0.getIntrinsicWidth() / 2));
            int s = (int) (od7Var.X.s() - (gyb.R0.getIntrinsicHeight() / 2));
            Drawable drawable = gyb.R0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, gyb.R0.getIntrinsicHeight() + s);
            gyb.R0.draw(canvas);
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
