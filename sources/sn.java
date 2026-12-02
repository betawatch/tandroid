// default package

import android.animation.TypeEvaluator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class sn implements TypeEvaluator {
    public a68[] a;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        a68[] a68VarArr = (a68[]) obj;
        a68[] a68VarArr2 = (a68[]) obj2;
        if (!g1f.a(a68VarArr, a68VarArr2)) {
            te6.i("Can't interpolate between two incompatible pathData");
            return null;
        }
        if (!g1f.a(this.a, a68VarArr)) {
            this.a = g1f.e(a68VarArr);
        }
        int i = 0;
        while (true) {
            int length = a68VarArr.length;
            a68[] a68VarArr3 = this.a;
            if (i >= length) {
                return a68VarArr3;
            }
            a68 a68Var = a68VarArr3[i];
            a68 a68Var2 = a68VarArr[i];
            a68 a68Var3 = a68VarArr2[i];
            a68Var.getClass();
            a68Var.a = a68Var2.a;
            int i2 = 0;
            while (true) {
                float[] fArr = a68Var2.b;
                if (i2 < fArr.length) {
                    a68Var.b[i2] = (a68Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                    i2++;
                }
            }
            i++;
        }
    }
}
