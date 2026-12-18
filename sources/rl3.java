// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rl3 extends pq2 {
    public int H;
    public final /* synthetic */ Drawable I;
    public final /* synthetic */ Drawable J;
    public final /* synthetic */ qn3 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rl3(qn3 qn3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.K = qn3Var;
        this.I = drawable3;
        this.J = drawable4;
    }

    @Override // pq2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        qn3 qn3Var = this.K;
        int i = qn3Var.b;
        int f = qn3Var.f(i == 0 ? j6c.m8 : j6c.G8);
        if (this.H != f) {
            this.H = f;
            int f2 = lq2.f(0.1f, qn3Var.f(i == 0 ? j6c.u8 : j6c.J8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.I.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.J.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
