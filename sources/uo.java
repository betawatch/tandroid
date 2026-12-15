// default package

import android.animation.TypeEvaluator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class uo implements TypeEvaluator {
    public da8[] a;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        da8[] da8VarArr = (da8[]) obj;
        da8[] da8VarArr2 = (da8[]) obj2;
        if (!l6f.a(da8VarArr, da8VarArr2)) {
            ei6.j("Can't interpolate between two incompatible pathData");
            return null;
        }
        if (!l6f.a(this.a, da8VarArr)) {
            this.a = l6f.e(da8VarArr);
        }
        int i = 0;
        while (true) {
            int length = da8VarArr.length;
            da8[] da8VarArr3 = this.a;
            if (i >= length) {
                return da8VarArr3;
            }
            da8 da8Var = da8VarArr3[i];
            da8 da8Var2 = da8VarArr[i];
            da8 da8Var3 = da8VarArr2[i];
            da8Var.getClass();
            da8Var.a = da8Var2.a;
            int i2 = 0;
            while (true) {
                float[] fArr = da8Var2.b;
                if (i2 < fArr.length) {
                    da8Var.b[i2] = (da8Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                    i2++;
                }
            }
            i++;
        }
    }
}
