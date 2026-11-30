// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qg3 extends in2 {
    public int E;
    public final /* synthetic */ Drawable F;
    public final /* synthetic */ Drawable G;
    public final /* synthetic */ ri3 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg3(ri3 ri3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = ri3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override // in2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ri3 ri3Var = this.H;
        int i = ri3Var.b;
        int f = ri3Var.f(i == 0 ? pqb.s8 : pqb.M8);
        if (this.E != f) {
            this.E = f;
            int f2 = en2.f(0.1f, ri3Var.f(i == 0 ? pqb.A8 : pqb.P8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
