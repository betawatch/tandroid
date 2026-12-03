// default package

import android.animation.TypeEvaluator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class go implements TypeEvaluator {
    public q68[] a;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        q68[] q68VarArr = (q68[]) obj;
        q68[] q68VarArr2 = (q68[]) obj2;
        if (!e2f.a(q68VarArr, q68VarArr2)) {
            of6.i("Can't interpolate between two incompatible pathData");
            return null;
        }
        if (!e2f.a(this.a, q68VarArr)) {
            this.a = e2f.e(q68VarArr);
        }
        int i = 0;
        while (true) {
            int length = q68VarArr.length;
            q68[] q68VarArr3 = this.a;
            if (i >= length) {
                return q68VarArr3;
            }
            q68 q68Var = q68VarArr3[i];
            q68 q68Var2 = q68VarArr[i];
            q68 q68Var3 = q68VarArr2[i];
            q68Var.getClass();
            q68Var.a = q68Var2.a;
            int i2 = 0;
            while (true) {
                float[] fArr = q68Var2.b;
                if (i2 < fArr.length) {
                    q68Var.b[i2] = (q68Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                    i2++;
                }
            }
            i++;
        }
    }
}
