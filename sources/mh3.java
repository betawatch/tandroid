// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class mh3 extends co2 {
    public int E;
    public final /* synthetic */ Drawable F;
    public final /* synthetic */ Drawable G;
    public final /* synthetic */ nj3 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh3(nj3 nj3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = nj3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override // co2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        nj3 nj3Var = this.H;
        int i = nj3Var.b;
        int f = nj3Var.f(i == 0 ? etb.s8 : etb.M8);
        if (this.E != f) {
            this.E = f;
            int f2 = yn2.f(0.1f, nj3Var.f(i == 0 ? etb.A8 : etb.P8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
