// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        int f = nj3Var.f(i == 0 ? ctb.s8 : ctb.M8);
        if (this.E != f) {
            this.E = f;
            int f2 = yn2.f(0.1f, nj3Var.f(i == 0 ? ctb.A8 : ctb.P8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
