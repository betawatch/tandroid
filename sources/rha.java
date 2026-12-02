// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class rha {
    public final g11 a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public boolean l;

    public rha(g11 g11Var) {
        this.a = g11Var;
    }

    public final void a(RectF rectF) {
        g11 g11Var = this.a;
        if (g11Var.n() == 4) {
            float f = this.b;
            float f2 = this.k;
            float f3 = this.c;
            rectF.set(f - f2, f3 - f2, f + f2, f3 + f2);
            rectF.union(this.d, this.e);
            rectF.union(this.i, this.j);
        } else {
            float max = Math.max(Math.abs(this.d), Math.abs(this.e));
            float f4 = this.b;
            float f5 = max * 1.42f;
            float f6 = this.c;
            rectF.set(f4 - f5, f6 - f5, f4 + f5, f6 + f5);
            if (g11Var.n() == 3) {
                rectF.union(this.i, this.j);
            }
        }
        float f7 = (-this.f) - 3.0f;
        rectF.inset(f7, f7);
    }
}
