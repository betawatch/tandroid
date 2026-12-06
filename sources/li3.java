// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class li3 extends uo2 {
    public int E;
    public final /* synthetic */ Drawable F;
    public final /* synthetic */ Drawable G;
    public final /* synthetic */ mk3 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li3(mk3 mk3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = mk3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override // uo2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        mk3 mk3Var = this.H;
        int i = mk3Var.b;
        int f = mk3Var.f(i == 0 ? svb.s8 : svb.M8);
        if (this.E != f) {
            this.E = f;
            int f2 = qo2.f(0.1f, mk3Var.f(i == 0 ? svb.A8 : svb.P8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
