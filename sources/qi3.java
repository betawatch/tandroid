// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class qi3 extends zo2 {
    public int E;
    public final /* synthetic */ Drawable F;
    public final /* synthetic */ Drawable G;
    public final /* synthetic */ pk3 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi3(pk3 pk3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = pk3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override // zo2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        pk3 pk3Var = this.H;
        int i = pk3Var.b;
        int f = pk3Var.f(i == 0 ? jwb.s8 : jwb.M8);
        if (this.E != f) {
            this.E = f;
            int f2 = vo2.f(0.1f, pk3Var.f(i == 0 ? jwb.A8 : jwb.P8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
