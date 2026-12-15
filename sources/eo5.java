// default package

import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class eo5 extends w1a {
    public final Map K;
    public hu3 L;

    public eo5(w37 w37Var, pu3 pu3Var, mu3 mu3Var, Map map) {
        super(w37Var, pu3Var, mu3Var);
        this.K = map;
    }

    @Override // w1a
    public final is4 q(is4 is4Var) {
        hu3 hu3Var;
        hu3 hu3Var2 = this.L;
        if (hu3Var2 == null) {
            hu3Var2 = is4Var.x;
        }
        if (hu3Var2 != null && (hu3Var = (hu3) this.K.get(hu3Var2.c)) != null) {
            hu3Var2 = hu3Var;
        }
        lm7 lm7Var = is4Var.m;
        lm7 lm7Var2 = null;
        if (lm7Var != null) {
            jm7[] jm7VarArr = lm7Var.a;
            int length = jm7VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                jm7 jm7Var = jm7VarArr[i2];
                if ((jm7Var instanceof wv8) && "com.apple.streaming.transportStreamTimestamp".equals(((wv8) jm7Var).b)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    jm7[] jm7VarArr2 = new jm7[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            jm7VarArr2[i < i2 ? i : i - 1] = jm7VarArr[i];
                        }
                        i++;
                    }
                    lm7Var2 = new lm7(jm7VarArr2);
                }
            }
            if (hu3Var2 == is4Var.x || lm7Var != is4Var.m) {
                hs4 a = is4Var.a();
                a.w = hu3Var2;
                a.l = lm7Var;
                is4Var = new is4(a);
            }
            return super.q(is4Var);
        }
        lm7Var = lm7Var2;
        if (hu3Var2 == is4Var.x) {
        }
        hs4 a2 = is4Var.a();
        a2.w = hu3Var2;
        a2.l = lm7Var;
        is4Var = new is4(a2);
        return super.q(is4Var);
    }
}
