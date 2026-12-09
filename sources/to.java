// default package

import android.animation.TypeEvaluator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class to implements TypeEvaluator {
    public l98[] a;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        l98[] l98VarArr = (l98[]) obj;
        l98[] l98VarArr2 = (l98[]) obj2;
        if (!x4f.a(l98VarArr, l98VarArr2)) {
            jh6.j("Can't interpolate between two incompatible pathData");
            return null;
        }
        if (!x4f.a(this.a, l98VarArr)) {
            this.a = x4f.e(l98VarArr);
        }
        int i = 0;
        while (true) {
            int length = l98VarArr.length;
            l98[] l98VarArr3 = this.a;
            if (i >= length) {
                return l98VarArr3;
            }
            l98 l98Var = l98VarArr3[i];
            l98 l98Var2 = l98VarArr[i];
            l98 l98Var3 = l98VarArr2[i];
            l98Var.getClass();
            l98Var.a = l98Var2.a;
            int i2 = 0;
            while (true) {
                float[] fArr = l98Var2.b;
                if (i2 < fArr.length) {
                    l98Var.b[i2] = (l98Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                    i2++;
                }
            }
            i++;
        }
    }
}
