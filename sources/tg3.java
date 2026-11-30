// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tg3 extends jn2 {
    public int E;
    public final /* synthetic */ Drawable F;
    public final /* synthetic */ Drawable G;
    public final /* synthetic */ ui3 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tg3(ui3 ui3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = ui3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override // jn2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ui3 ui3Var = this.H;
        int i = ui3Var.b;
        int f = ui3Var.f(i == 0 ? xrb.s8 : xrb.M8);
        if (this.E != f) {
            this.E = f;
            int f2 = fn2.f(0.1f, ui3Var.f(i == 0 ? xrb.A8 : xrb.P8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
