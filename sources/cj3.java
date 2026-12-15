// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class cj3 extends lp2 {
    public int E;
    public final /* synthetic */ Drawable F;
    public final /* synthetic */ Drawable G;
    public final /* synthetic */ cl3 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj3(cl3 cl3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = cl3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override // lp2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        cl3 cl3Var = this.H;
        int i = cl3Var.b;
        int f = cl3Var.f(i == 0 ? vxb.m8 : vxb.G8);
        if (this.E != f) {
            this.E = f;
            int f2 = hp2.f(0.1f, cl3Var.f(i == 0 ? vxb.u8 : vxb.J8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
