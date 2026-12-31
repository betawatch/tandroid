// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ai3 extends in2 {
    public int H;
    public final /* synthetic */ Drawable I;
    public final /* synthetic */ Drawable J;
    public final /* synthetic */ bk3 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai3(bk3 bk3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.K = bk3Var;
        this.I = drawable3;
        this.J = drawable4;
    }

    @Override // in2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        bk3 bk3Var = this.K;
        int i = bk3Var.b;
        int f = bk3Var.f(i == 0 ? ave.m8 : ave.G8);
        if (this.H != f) {
            this.H = f;
            int f2 = en2.f(0.1f, bk3Var.f(i == 0 ? ave.u8 : ave.J8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.I.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.J.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
