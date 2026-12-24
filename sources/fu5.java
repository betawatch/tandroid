// default package

import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fu5 extends aba {
    public final Map K;
    public dy3 L;

    public fu5(b73 b73Var, ly3 ly3Var, iy3 iy3Var, Map map) {
        super(b73Var, ly3Var, iy3Var);
        this.K = map;
    }

    @Override // aba
    public final ix4 q(ix4 ix4Var) {
        dy3 dy3Var;
        dy3 dy3Var2 = this.L;
        if (dy3Var2 == null) {
            dy3Var2 = ix4Var.x;
        }
        if (dy3Var2 != null && (dy3Var = (dy3) this.K.get(dy3Var2.c)) != null) {
            dy3Var2 = dy3Var;
        }
        qt7 qt7Var = ix4Var.m;
        qt7 qt7Var2 = null;
        if (qt7Var != null) {
            ot7[] ot7VarArr = qt7Var.a;
            int length = ot7VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                ot7 ot7Var = ot7VarArr[i2];
                if ((ot7Var instanceof e49) && "com.apple.streaming.transportStreamTimestamp".equals(((e49) ot7Var).b)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    ot7[] ot7VarArr2 = new ot7[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            ot7VarArr2[i < i2 ? i : i - 1] = ot7VarArr[i];
                        }
                        i++;
                    }
                    qt7Var2 = new qt7(ot7VarArr2);
                }
            }
            if (dy3Var2 == ix4Var.x || qt7Var != ix4Var.m) {
                hx4 a = ix4Var.a();
                a.w = dy3Var2;
                a.l = qt7Var;
                ix4Var = new ix4(a);
            }
            return super.q(ix4Var);
        }
        qt7Var = qt7Var2;
        if (dy3Var2 == ix4Var.x) {
        }
        hx4 a2 = ix4Var.a();
        a2.w = dy3Var2;
        a2.l = qt7Var;
        ix4Var = new ix4(a2);
        return super.q(ix4Var);
    }
}
