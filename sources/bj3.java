// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class bj3 extends jp2 {
    public int E;
    public final /* synthetic */ Drawable F;
    public final /* synthetic */ Drawable G;
    public final /* synthetic */ cl3 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj3(cl3 cl3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = cl3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override // jp2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        cl3 cl3Var = this.H;
        int i = cl3Var.b;
        int f = cl3Var.f(i == 0 ? p0c.m8 : p0c.G8);
        if (this.E != f) {
            this.E = f;
            int f2 = fp2.f(0.1f, cl3Var.f(i == 0 ? p0c.u8 : p0c.J8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
