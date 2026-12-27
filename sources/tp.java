// default package

import android.animation.TypeEvaluator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tp implements TypeEvaluator {
    public hh8[] a;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        hh8[] hh8VarArr = (hh8[]) obj;
        hh8[] hh8VarArr2 = (hh8[]) obj2;
        if (!y1h.a(hh8VarArr, hh8VarArr2)) {
            no6.j("Can't interpolate between two incompatible pathData");
            return null;
        }
        if (!y1h.a(this.a, hh8VarArr)) {
            this.a = y1h.e(hh8VarArr);
        }
        int i = 0;
        while (true) {
            int length = hh8VarArr.length;
            hh8[] hh8VarArr3 = this.a;
            if (i >= length) {
                return hh8VarArr3;
            }
            hh8 hh8Var = hh8VarArr3[i];
            hh8 hh8Var2 = hh8VarArr[i];
            hh8 hh8Var3 = hh8VarArr2[i];
            hh8Var.getClass();
            hh8Var.a = hh8Var2.a;
            int i2 = 0;
            while (true) {
                float[] fArr = hh8Var2.b;
                if (i2 < fArr.length) {
                    hh8Var.b[i2] = (hh8Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                    i2++;
                }
            }
            i++;
        }
    }
}
