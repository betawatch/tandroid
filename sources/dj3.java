// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class dj3 extends lp2 {
    public int E;
    public final /* synthetic */ Drawable F;
    public final /* synthetic */ Drawable G;
    public final /* synthetic */ dl3 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj3(dl3 dl3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = dl3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override // lp2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        dl3 dl3Var = this.H;
        int i = dl3Var.b;
        int f = dl3Var.f(i == 0 ? eyb.m8 : eyb.G8);
        if (this.E != f) {
            this.E = f;
            int f2 = hp2.f(0.1f, dl3Var.f(i == 0 ? eyb.u8 : eyb.J8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
