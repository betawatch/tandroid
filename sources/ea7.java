// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ea7 extends g92 {
    public final /* synthetic */ ia7 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea7(ia7 ia7Var, Context context) {
        super(context, null, false, null);
        this.B0 = ia7Var;
    }

    @Override // g92, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ia7 ia7Var = this.B0;
        ia7Var.X.i0(ia7Var.c0.getAvatarImageView().getX(), ia7Var.c0.getAvatarImageView().getY(), ia7Var.c0.getAvatarImageView().getWidth(), ia7Var.c0.getAvatarImageView().getHeight());
        if (ia7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, ia7Var.X.r(), ia7Var.X.s());
            ia7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (ia7Var.Y) {
            int r = (int) (ia7Var.X.r() - (etb.T0.getIntrinsicWidth() / 2));
            int s = (int) (ia7Var.X.s() - (etb.T0.getIntrinsicHeight() / 2));
            Drawable drawable = etb.T0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, etb.T0.getIntrinsicHeight() + s);
            etb.T0.draw(canvas);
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
