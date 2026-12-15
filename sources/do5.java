// default package

import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class do5 extends v1a {
    public final Map K;
    public gu3 L;

    public do5(v37 v37Var, ou3 ou3Var, lu3 lu3Var, Map map) {
        super(v37Var, ou3Var, lu3Var);
        this.K = map;
    }

    @Override // v1a
    public final hs4 q(hs4 hs4Var) {
        gu3 gu3Var;
        gu3 gu3Var2 = this.L;
        if (gu3Var2 == null) {
            gu3Var2 = hs4Var.x;
        }
        if (gu3Var2 != null && (gu3Var = (gu3) this.K.get(gu3Var2.c)) != null) {
            gu3Var2 = gu3Var;
        }
        km7 km7Var = hs4Var.m;
        km7 km7Var2 = null;
        if (km7Var != null) {
            im7[] im7VarArr = km7Var.a;
            int length = im7VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                im7 im7Var = im7VarArr[i2];
                if ((im7Var instanceof vv8) && "com.apple.streaming.transportStreamTimestamp".equals(((vv8) im7Var).b)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    im7[] im7VarArr2 = new im7[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            im7VarArr2[i < i2 ? i : i - 1] = im7VarArr[i];
                        }
                        i++;
                    }
                    km7Var2 = new km7(im7VarArr2);
                }
            }
            if (gu3Var2 == hs4Var.x || km7Var != hs4Var.m) {
                gs4 a = hs4Var.a();
                a.w = gu3Var2;
                a.l = km7Var;
                hs4Var = new hs4(a);
            }
            return super.q(hs4Var);
        }
        km7Var = km7Var2;
        if (gu3Var2 == hs4Var.x) {
        }
        gs4 a2 = hs4Var.a();
        a2.w = gu3Var2;
        a2.l = km7Var;
        hs4Var = new hs4(a2);
        return super.q(hs4Var);
    }
}
