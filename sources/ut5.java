// default package

import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ut5 extends t9a {
    public final Map K;
    public wx3 L;

    public ut5(s63 s63Var, ey3 ey3Var, by3 by3Var, Map map) {
        super(s63Var, ey3Var, by3Var);
        this.K = map;
    }

    @Override // t9a
    public final bx4 q(bx4 bx4Var) {
        wx3 wx3Var;
        wx3 wx3Var2 = this.L;
        if (wx3Var2 == null) {
            wx3Var2 = bx4Var.x;
        }
        if (wx3Var2 != null && (wx3Var = (wx3) this.K.get(wx3Var2.c)) != null) {
            wx3Var2 = wx3Var;
        }
        ys7 ys7Var = bx4Var.m;
        ys7 ys7Var2 = null;
        if (ys7Var != null) {
            ws7[] ws7VarArr = ys7Var.a;
            int length = ws7VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                ws7 ws7Var = ws7VarArr[i2];
                if ((ws7Var instanceof z29) && "com.apple.streaming.transportStreamTimestamp".equals(((z29) ws7Var).b)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    ws7[] ws7VarArr2 = new ws7[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            ws7VarArr2[i < i2 ? i : i - 1] = ws7VarArr[i];
                        }
                        i++;
                    }
                    ys7Var2 = new ys7(ws7VarArr2);
                }
            }
            if (wx3Var2 == bx4Var.x || ys7Var != bx4Var.m) {
                ax4 a = bx4Var.a();
                a.w = wx3Var2;
                a.l = ys7Var;
                bx4Var = new bx4(a);
            }
            return super.q(bx4Var);
        }
        ys7Var = ys7Var2;
        if (wx3Var2 == bx4Var.x) {
        }
        ax4 a2 = bx4Var.a();
        a2.w = wx3Var2;
        a2.l = ys7Var;
        bx4Var = new bx4(a2);
        return super.q(bx4Var);
    }
}
