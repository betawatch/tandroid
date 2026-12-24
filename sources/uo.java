// default package

import android.animation.TypeEvaluator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class uo implements TypeEvaluator {
    public yb8[] a;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        yb8[] yb8VarArr = (yb8[]) obj;
        yb8[] yb8VarArr2 = (yb8[]) obj2;
        if (!caf.a(yb8VarArr, yb8VarArr2)) {
            vi6.i("Can't interpolate between two incompatible pathData");
            return null;
        }
        if (!caf.a(this.a, yb8VarArr)) {
            this.a = caf.e(yb8VarArr);
        }
        int i = 0;
        while (true) {
            int length = yb8VarArr.length;
            yb8[] yb8VarArr3 = this.a;
            if (i >= length) {
                return yb8VarArr3;
            }
            yb8 yb8Var = yb8VarArr3[i];
            yb8 yb8Var2 = yb8VarArr[i];
            yb8 yb8Var3 = yb8VarArr2[i];
            yb8Var.getClass();
            yb8Var.a = yb8Var2.a;
            int i2 = 0;
            while (true) {
                float[] fArr = yb8Var2.b;
                if (i2 < fArr.length) {
                    yb8Var.b[i2] = (yb8Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                    i2++;
                }
            }
            i++;
        }
    }
}
