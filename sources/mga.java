// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mga {
    public final v01 a;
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

    public mga(v01 v01Var) {
        this.a = v01Var;
    }

    public final void a(RectF rectF) {
        v01 v01Var = this.a;
        if (v01Var.n() == 4) {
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
            if (v01Var.n() == 3) {
                rectF.union(this.i, this.j);
            }
        }
        float f7 = (-this.f) - 3.0f;
        rectF.inset(f7, f7);
    }
}
