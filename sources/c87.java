// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class c87 extends l82 {
    public final /* synthetic */ g87 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c87(g87 g87Var, Context context) {
        super(context, null, false, null);
        this.B0 = g87Var;
    }

    @Override // l82, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        g87 g87Var = this.B0;
        g87Var.X.i0(g87Var.c0.getAvatarImageView().getX(), g87Var.c0.getAvatarImageView().getY(), g87Var.c0.getAvatarImageView().getWidth(), g87Var.c0.getAvatarImageView().getHeight());
        if (g87Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, g87Var.X.r(), g87Var.X.s());
            g87Var.X.h(canvas, null);
            canvas.restore();
        }
        if (g87Var.Y) {
            int r = (int) (g87Var.X.r() - (pqb.T0.getIntrinsicWidth() / 2));
            int s = (int) (g87Var.X.s() - (pqb.T0.getIntrinsicHeight() / 2));
            Drawable drawable = pqb.T0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, pqb.T0.getIntrinsicHeight() + s);
            pqb.T0.draw(canvas);
        }
    }

    @Override // l82, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0.X.I();
    }

    @Override // l82, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B0.X.K();
    }
}
