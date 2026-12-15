// default package

import android.animation.TypeEvaluator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class uo implements TypeEvaluator {
    public ga8[] a;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        ga8[] ga8VarArr = (ga8[]) obj;
        ga8[] ga8VarArr2 = (ga8[]) obj2;
        if (!v6f.a(ga8VarArr, ga8VarArr2)) {
            gi6.j("Can't interpolate between two incompatible pathData");
            return null;
        }
        if (!v6f.a(this.a, ga8VarArr)) {
            this.a = v6f.e(ga8VarArr);
        }
        int i = 0;
        while (true) {
            int length = ga8VarArr.length;
            ga8[] ga8VarArr3 = this.a;
            if (i >= length) {
                return ga8VarArr3;
            }
            ga8 ga8Var = ga8VarArr3[i];
            ga8 ga8Var2 = ga8VarArr[i];
            ga8 ga8Var3 = ga8VarArr2[i];
            ga8Var.getClass();
            ga8Var.a = ga8Var2.a;
            int i2 = 0;
            while (true) {
                float[] fArr = ga8Var2.b;
                if (i2 < fArr.length) {
                    ga8Var.b[i2] = (ga8Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                    i2++;
                }
            }
            i++;
        }
    }
}
