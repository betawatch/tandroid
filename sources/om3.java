// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class om3 extends kr2 {
    public int H;
    public final /* synthetic */ Drawable I;
    public final /* synthetic */ Drawable J;
    public final /* synthetic */ oo3 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om3(oo3 oo3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.K = oo3Var;
        this.I = drawable3;
        this.J = drawable4;
    }

    @Override // kr2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        oo3 oo3Var = this.K;
        int i = oo3Var.b;
        int f = oo3Var.f(i == 0 ? ord.m8 : ord.G8);
        if (this.H != f) {
            this.H = f;
            int f2 = gr2.f(0.1f, oo3Var.f(i == 0 ? ord.u8 : ord.J8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.I.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.J.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
