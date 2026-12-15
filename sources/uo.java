// default package

import android.animation.TypeEvaluator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class uo implements TypeEvaluator {
    public ja8[] a;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        ja8[] ja8VarArr = (ja8[]) obj;
        ja8[] ja8VarArr2 = (ja8[]) obj2;
        if (!z6f.a(ja8VarArr, ja8VarArr2)) {
            ji6.j("Can't interpolate between two incompatible pathData");
            return null;
        }
        if (!z6f.a(this.a, ja8VarArr)) {
            this.a = z6f.e(ja8VarArr);
        }
        int i = 0;
        while (true) {
            int length = ja8VarArr.length;
            ja8[] ja8VarArr3 = this.a;
            if (i >= length) {
                return ja8VarArr3;
            }
            ja8 ja8Var = ja8VarArr3[i];
            ja8 ja8Var2 = ja8VarArr[i];
            ja8 ja8Var3 = ja8VarArr2[i];
            ja8Var.getClass();
            ja8Var.a = ja8Var2.a;
            int i2 = 0;
            while (true) {
                float[] fArr = ja8Var2.b;
                if (i2 < fArr.length) {
                    ja8Var.b[i2] = (ja8Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                    i2++;
                }
            }
            i++;
        }
    }
}
