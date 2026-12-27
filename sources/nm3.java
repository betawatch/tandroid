// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class nm3 extends jr2 {
    public int H;
    public final /* synthetic */ Drawable I;
    public final /* synthetic */ Drawable J;
    public final /* synthetic */ no3 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm3(no3 no3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.K = no3Var;
        this.I = drawable3;
        this.J = drawable4;
    }

    @Override // jr2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        no3 no3Var = this.K;
        int i = no3Var.b;
        int f = no3Var.f(i == 0 ? fqd.m8 : fqd.G8);
        if (this.H != f) {
            this.H = f;
            int f2 = fr2.f(0.1f, no3Var.f(i == 0 ? fqd.u8 : fqd.J8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.I.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.J.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
