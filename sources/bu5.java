// default package

import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bu5 extends aaa {
    public final Map K;
    public by3 L;

    public bu5(z63 z63Var, jy3 jy3Var, gy3 gy3Var, Map map) {
        super(z63Var, jy3Var, gy3Var);
        this.K = map;
    }

    @Override // aaa
    public final gx4 q(gx4 gx4Var) {
        by3 by3Var;
        by3 by3Var2 = this.L;
        if (by3Var2 == null) {
            by3Var2 = gx4Var.x;
        }
        if (by3Var2 != null && (by3Var = (by3) this.K.get(by3Var2.c)) != null) {
            by3Var2 = by3Var;
        }
        ct7 ct7Var = gx4Var.m;
        ct7 ct7Var2 = null;
        if (ct7Var != null) {
            at7[] at7VarArr = ct7Var.a;
            int length = at7VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                at7 at7Var = at7VarArr[i2];
                if ((at7Var instanceof e39) && "com.apple.streaming.transportStreamTimestamp".equals(((e39) at7Var).b)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    at7[] at7VarArr2 = new at7[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            at7VarArr2[i < i2 ? i : i - 1] = at7VarArr[i];
                        }
                        i++;
                    }
                    ct7Var2 = new ct7(at7VarArr2);
                }
            }
            if (by3Var2 == gx4Var.x || ct7Var != gx4Var.m) {
                fx4 a = gx4Var.a();
                a.w = by3Var2;
                a.l = ct7Var;
                gx4Var = new gx4(a);
            }
            return super.q(gx4Var);
        }
        ct7Var = ct7Var2;
        if (by3Var2 == gx4Var.x) {
        }
        fx4 a2 = gx4Var.a();
        a2.w = by3Var2;
        a2.l = ct7Var;
        gx4Var = new gx4(a2);
        return super.q(gx4Var);
    }
}
