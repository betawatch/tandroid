// default package

import android.animation.TypeEvaluator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tp implements TypeEvaluator {
    public hi8[] a;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        hi8[] hi8VarArr = (hi8[]) obj;
        hi8[] hi8VarArr2 = (hi8[]) obj2;
        if (!m3h.a(hi8VarArr, hi8VarArr2)) {
            po6.j("Can't interpolate between two incompatible pathData");
            return null;
        }
        if (!m3h.a(this.a, hi8VarArr)) {
            this.a = m3h.e(hi8VarArr);
        }
        int i = 0;
        while (true) {
            int length = hi8VarArr.length;
            hi8[] hi8VarArr3 = this.a;
            if (i >= length) {
                return hi8VarArr3;
            }
            hi8 hi8Var = hi8VarArr3[i];
            hi8 hi8Var2 = hi8VarArr[i];
            hi8 hi8Var3 = hi8VarArr2[i];
            hi8Var.getClass();
            hi8Var.a = hi8Var2.a;
            int i2 = 0;
            while (true) {
                float[] fArr = hi8Var2.b;
                if (i2 < fArr.length) {
                    hi8Var.b[i2] = (hi8Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                    i2++;
                }
            }
            i++;
        }
    }
}
