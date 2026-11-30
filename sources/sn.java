// default package

import android.animation.TypeEvaluator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class sn implements TypeEvaluator {
    public o38[] a;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        o38[] o38VarArr = (o38[]) obj;
        o38[] o38VarArr2 = (o38[]) obj2;
        if (!fye.a(o38VarArr, o38VarArr2)) {
            kr5.i("Can't interpolate between two incompatible pathData");
            return null;
        }
        if (!fye.a(this.a, o38VarArr)) {
            this.a = fye.e(o38VarArr);
        }
        int i = 0;
        while (true) {
            int length = o38VarArr.length;
            o38[] o38VarArr3 = this.a;
            if (i >= length) {
                return o38VarArr3;
            }
            o38 o38Var = o38VarArr3[i];
            o38 o38Var2 = o38VarArr[i];
            o38 o38Var3 = o38VarArr2[i];
            o38Var.getClass();
            o38Var.a = o38Var2.a;
            int i2 = 0;
            while (true) {
                float[] fArr = o38Var2.b;
                if (i2 < fArr.length) {
                    o38Var.b[i2] = (o38Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                    i2++;
                }
            }
            i++;
        }
    }
}
