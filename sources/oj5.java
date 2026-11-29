// default package

import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class oj5 extends rv9 {
    public final Map K;
    public ps3 L;

    public oj5(oz6 oz6Var, xs3 xs3Var, us3 us3Var, Map map) {
        super(oz6Var, xs3Var, us3Var);
        this.K = map;
    }

    @Override // rv9
    public final np4 q(np4 np4Var) {
        ps3 ps3Var;
        ps3 ps3Var2 = this.L;
        if (ps3Var2 == null) {
            ps3Var2 = np4Var.x;
        }
        if (ps3Var2 != null && (ps3Var = (ps3) this.K.get(ps3Var2.c)) != null) {
            ps3Var2 = ps3Var;
        }
        yh7 yh7Var = np4Var.m;
        yh7 yh7Var2 = null;
        if (yh7Var != null) {
            wh7[] wh7VarArr = yh7Var.a;
            int length = wh7VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                wh7 wh7Var = wh7VarArr[i2];
                if ((wh7Var instanceof mp8) && "com.apple.streaming.transportStreamTimestamp".equals(((mp8) wh7Var).b)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    wh7[] wh7VarArr2 = new wh7[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            wh7VarArr2[i < i2 ? i : i - 1] = wh7VarArr[i];
                        }
                        i++;
                    }
                    yh7Var2 = new yh7(wh7VarArr2);
                }
            }
            if (ps3Var2 == np4Var.x || yh7Var != np4Var.m) {
                mp4 a = np4Var.a();
                a.w = ps3Var2;
                a.l = yh7Var;
                np4Var = new np4(a);
            }
            return super.q(np4Var);
        }
        yh7Var = yh7Var2;
        if (ps3Var2 == np4Var.x) {
        }
        mp4 a2 = np4Var.a();
        a2.w = ps3Var2;
        a2.l = yh7Var;
        np4Var = new np4(a2);
        return super.q(np4Var);
    }
}
