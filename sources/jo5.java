// default package

import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jo5 extends w2a {
    public final Map K;
    public xu3 L;

    public jo5(cl2 cl2Var, fv3 fv3Var, cv3 cv3Var, Map map) {
        super(cl2Var, fv3Var, cv3Var);
        this.K = map;
    }

    @Override // w2a
    public final et4 q(et4 et4Var) {
        xu3 xu3Var;
        xu3 xu3Var2 = this.L;
        if (xu3Var2 == null) {
            xu3Var2 = et4Var.x;
        }
        if (xu3Var2 != null && (xu3Var = (xu3) this.K.get(xu3Var2.c)) != null) {
            xu3Var2 = xu3Var;
        }
        on7 on7Var = et4Var.m;
        on7 on7Var2 = null;
        if (on7Var != null) {
            mn7[] mn7VarArr = on7Var.a;
            int length = mn7VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                mn7 mn7Var = mn7VarArr[i2];
                if ((mn7Var instanceof gx8) && "com.apple.streaming.transportStreamTimestamp".equals(((gx8) mn7Var).b)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    mn7[] mn7VarArr2 = new mn7[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            mn7VarArr2[i < i2 ? i : i - 1] = mn7VarArr[i];
                        }
                        i++;
                    }
                    on7Var2 = new on7(mn7VarArr2);
                }
            }
            if (xu3Var2 == et4Var.x || on7Var != et4Var.m) {
                dt4 a = et4Var.a();
                a.w = xu3Var2;
                a.l = on7Var;
                et4Var = new et4(a);
            }
            return super.q(et4Var);
        }
        on7Var = on7Var2;
        if (xu3Var2 == et4Var.x) {
        }
        dt4 a2 = et4Var.a();
        a2.w = xu3Var2;
        a2.l = on7Var;
        et4Var = new et4(a2);
        return super.q(et4Var);
    }
}
