// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ri3 extends zo2 {
    public int E;
    public final /* synthetic */ Drawable F;
    public final /* synthetic */ Drawable G;
    public final /* synthetic */ qk3 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri3(qk3 qk3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = qk3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override // zo2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        qk3 qk3Var = this.H;
        int i = qk3Var.b;
        int f = qk3Var.f(i == 0 ? nwb.s8 : nwb.M8);
        if (this.E != f) {
            this.E = f;
            int f2 = vo2.f(0.1f, qk3Var.f(i == 0 ? nwb.A8 : nwb.P8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
