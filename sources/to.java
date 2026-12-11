// default package

import android.animation.TypeEvaluator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class to implements TypeEvaluator {
    public b98[] a;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        b98[] b98VarArr = (b98[]) obj;
        b98[] b98VarArr2 = (b98[]) obj2;
        if (!o4f.a(b98VarArr, b98VarArr2)) {
            ih6.i("Can't interpolate between two incompatible pathData");
            return null;
        }
        if (!o4f.a(this.a, b98VarArr)) {
            this.a = o4f.e(b98VarArr);
        }
        int i = 0;
        while (true) {
            int length = b98VarArr.length;
            b98[] b98VarArr3 = this.a;
            if (i >= length) {
                return b98VarArr3;
            }
            b98 b98Var = b98VarArr3[i];
            b98 b98Var2 = b98VarArr[i];
            b98 b98Var3 = b98VarArr2[i];
            b98Var.getClass();
            b98Var.a = b98Var2.a;
            int i2 = 0;
            while (true) {
                float[] fArr = b98Var2.b;
                if (i2 < fArr.length) {
                    b98Var.b[i2] = (b98Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                    i2++;
                }
            }
            i++;
        }
    }
}
