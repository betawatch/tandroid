// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class qj3 extends vo2 {
    public int H;
    public final /* synthetic */ Drawable I;
    public final /* synthetic */ Drawable J;
    public final /* synthetic */ ql3 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj3(ql3 ql3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.K = ql3Var;
        this.I = drawable3;
        this.J = drawable4;
    }

    @Override // vo2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ql3 ql3Var = this.K;
        int i = ql3Var.b;
        int f = ql3Var.f(i == 0 ? aje.m8 : aje.G8);
        if (this.H != f) {
            this.H = f;
            int f2 = ro2.f(0.1f, ql3Var.f(i == 0 ? aje.u8 : aje.J8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.I.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.J.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
