// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class fi3 extends qo2 {
    public int E;
    public final /* synthetic */ Drawable F;
    public final /* synthetic */ Drawable G;
    public final /* synthetic */ gk3 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi3(gk3 gk3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = gk3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override // qo2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        gk3 gk3Var = this.H;
        int i = gk3Var.b;
        int f = gk3Var.f(i == 0 ? lvb.s8 : lvb.M8);
        if (this.E != f) {
            this.E = f;
            int f2 = mo2.f(0.1f, gk3Var.f(i == 0 ? lvb.A8 : lvb.P8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
