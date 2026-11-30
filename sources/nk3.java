// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nk3 extends fpb {
    public long E;
    public int F;
    public int G;
    public final /* synthetic */ rk3 H;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk3(rk3 rk3Var, Context context) {
        super(context);
        this.H = rk3Var;
    }

    @Override // fpb
    public final void a() {
        rk3 rk3Var = this.H;
        Drawable drawable = rk3Var.P;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            Drawable drawable2 = rk3Var.P;
            int i = this.F;
            drawable2.setBounds(i, this.G, bounds.width() + i, bounds.height() + this.G);
        }
    }

    @Override // fpb
    public final void b() {
        rk3 rk3Var = this.H;
        Drawable drawable = rk3Var.P;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int M = (int) (this.y * hl.M(3.0f));
            int i = bounds.left;
            this.F = i;
            int i2 = bounds.top;
            this.G = i2;
            rk3Var.P.setBounds(i + M, hl.M(1.0f) + i2, bounds.width() + this.F + M, bounds.height() + hl.M(1.0f) + this.G);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.E;
            if (j > 17) {
                j = 17;
            }
            this.E = elapsedRealtime;
            boolean z = this.x;
            float f = this.y;
            if (z) {
                float f2 = f - (j / 664.0f);
                this.y = f2;
                if (f2 <= 0.0f) {
                    this.x = false;
                    this.y = 0.0f;
                }
            } else {
                float f3 = (j / 664.0f) + f;
                this.y = f3;
                if (f3 >= 1.0f) {
                    this.x = true;
                    this.y = 1.0f;
                }
            }
            getTextView().invalidate();
        }
    }
}
