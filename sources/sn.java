// default package

import android.animation.TypeEvaluator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class sn implements TypeEvaluator {
    public y58[] a;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        y58[] y58VarArr = (y58[]) obj;
        y58[] y58VarArr2 = (y58[]) obj2;
        if (!f1f.a(y58VarArr, y58VarArr2)) {
            ue6.j("Can't interpolate between two incompatible pathData");
            return null;
        }
        if (!f1f.a(this.a, y58VarArr)) {
            this.a = f1f.e(y58VarArr);
        }
        int i = 0;
        while (true) {
            int length = y58VarArr.length;
            y58[] y58VarArr3 = this.a;
            if (i >= length) {
                return y58VarArr3;
            }
            y58 y58Var = y58VarArr3[i];
            y58 y58Var2 = y58VarArr[i];
            y58 y58Var3 = y58VarArr2[i];
            y58Var.getClass();
            y58Var.a = y58Var2.a;
            int i2 = 0;
            while (true) {
                float[] fArr = y58Var2.b;
                if (i2 < fArr.length) {
                    y58Var.b[i2] = (y58Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                    i2++;
                }
            }
            i++;
        }
    }
}
