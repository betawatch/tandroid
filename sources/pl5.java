// default package

import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class pl5 extends iy9 {
    public final Map K;
    public it3 L;

    public pl5(o17 o17Var, qt3 qt3Var, nt3 nt3Var, Map map) {
        super(o17Var, qt3Var, nt3Var);
        this.K = map;
    }

    @Override // iy9
    public final dr4 q(dr4 dr4Var) {
        it3 it3Var;
        it3 it3Var2 = this.L;
        if (it3Var2 == null) {
            it3Var2 = dr4Var.x;
        }
        if (it3Var2 != null && (it3Var = (it3) this.K.get(it3Var2.c)) != null) {
            it3Var2 = it3Var;
        }
        ak7 ak7Var = dr4Var.m;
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
            if (it3Var2 == dr4Var.x || ak7Var != dr4Var.m) {
                cr4 a = dr4Var.a();
                a.w = it3Var2;
                a.l = ak7Var;
                dr4Var = new dr4(a);
            }
            return super.q(dr4Var);
        }
        ak7Var = ak7Var2;
        if (it3Var2 == dr4Var.x) {
        }
        cr4 a2 = dr4Var.a();
        a2.w = it3Var2;
        a2.l = ak7Var;
        dr4Var = new dr4(a2);
        return super.q(dr4Var);
    }
}
