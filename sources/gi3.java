// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class gi3 extends qo2 {
    public int E;
    public final /* synthetic */ Drawable F;
    public final /* synthetic */ Drawable G;
    public final /* synthetic */ hk3 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi3(hk3 hk3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = hk3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override // qo2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        hk3 hk3Var = this.H;
        int i = hk3Var.b;
        int f = hk3Var.f(i == 0 ? wtb.s8 : wtb.M8);
        if (this.E != f) {
            this.E = f;
            int f2 = mo2.f(0.1f, hk3Var.f(i == 0 ? wtb.A8 : wtb.P8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
