// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qh3 extends go2 {
    public int E;
    public final /* synthetic */ Drawable F;
    public final /* synthetic */ Drawable G;
    public final /* synthetic */ pj3 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh3(pj3 pj3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = pj3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override // go2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        pj3 pj3Var = this.H;
        int i = pj3Var.b;
        int f = pj3Var.f(i == 0 ? brb.s8 : brb.M8);
        if (this.E != f) {
            this.E = f;
            int f2 = co2.f(0.1f, pj3Var.f(i == 0 ? brb.A8 : brb.P8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
