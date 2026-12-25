// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class tm3 extends qr2 {
    public int H;
    public final /* synthetic */ Drawable I;
    public final /* synthetic */ Drawable J;
    public final /* synthetic */ to3 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm3(to3 to3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.K = to3Var;
        this.I = drawable3;
        this.J = drawable4;
    }

    @Override // qr2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        to3 to3Var = this.K;
        int i = to3Var.b;
        int f = to3Var.f(i == 0 ? d7c.m8 : d7c.G8);
        if (this.H != f) {
            this.H = f;
            int f2 = mr2.f(0.1f, to3Var.f(i == 0 ? d7c.u8 : d7c.J8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.I.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.J.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
