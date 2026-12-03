// default package

import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ql5 extends iy9 {
    public final Map K;
    public jt3 L;

    public ql5(p17 p17Var, rt3 rt3Var, ot3 ot3Var, Map map) {
        super(p17Var, rt3Var, ot3Var);
        this.K = map;
    }

    @Override // iy9
    public final er4 q(er4 er4Var) {
        jt3 jt3Var;
        jt3 jt3Var2 = this.L;
        if (jt3Var2 == null) {
            jt3Var2 = er4Var.x;
        }
        if (jt3Var2 != null && (jt3Var = (jt3) this.K.get(jt3Var2.c)) != null) {
            jt3Var2 = jt3Var;
        }
        ak7 ak7Var = er4Var.m;
        ak7 ak7Var2 = null;
        if (ak7Var != null) {
            yj7[] yj7VarArr = ak7Var.a;
            int length = yj7VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                yj7 yj7Var = yj7VarArr[i2];
                if ((yj7Var instanceof fs8) && "com.apple.streaming.transportStreamTimestamp".equals(((fs8) yj7Var).b)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    yj7[] yj7VarArr2 = new yj7[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            yj7VarArr2[i < i2 ? i : i - 1] = yj7VarArr[i];
                        }
                        i++;
                    }
                    ak7Var2 = new ak7(yj7VarArr2);
                }
            }
            if (jt3Var2 == er4Var.x || ak7Var != er4Var.m) {
                dr4 a = er4Var.a();
                a.w = jt3Var2;
                a.l = ak7Var;
                er4Var = new er4(a);
            }
            return super.q(er4Var);
        }
        ak7Var = ak7Var2;
        if (jt3Var2 == er4Var.x) {
        }
        dr4 a2 = er4Var.a();
        a2.w = jt3Var2;
        a2.l = ak7Var;
        er4Var = new er4(a2);
        return super.q(er4Var);
    }
}
