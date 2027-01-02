// default package

import android.animation.TypeEvaluator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ip implements TypeEvaluator {
    public w48[] a;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        w48[] w48VarArr = (w48[]) obj;
        w48[] w48VarArr2 = (w48[]) obj2;
        if (!o6i.a(w48VarArr, w48VarArr2)) {
            ld6.l("Can't interpolate between two incompatible pathData");
            return null;
        }
        if (!o6i.a(this.a, w48VarArr)) {
            this.a = o6i.e(w48VarArr);
        }
        int i = 0;
        while (true) {
            int length = w48VarArr.length;
            w48[] w48VarArr3 = this.a;
            if (i >= length) {
                return w48VarArr3;
            }
            w48 w48Var = w48VarArr3[i];
            w48 w48Var2 = w48VarArr[i];
            w48 w48Var3 = w48VarArr2[i];
            w48Var.getClass();
            w48Var.a = w48Var2.a;
            int i2 = 0;
            while (true) {
                float[] fArr = w48Var2.b;
                if (i2 < fArr.length) {
                    w48Var.b[i2] = (w48Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                    i2++;
                }
            }
            i++;
        }
    }
}
