// default package

import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dm5 extends a0a {
    public final Map K;
    public ot3 L;

    public dm5(f27 f27Var, wt3 wt3Var, tt3 tt3Var, Map map) {
        super(f27Var, wt3Var, tt3Var);
        this.K = map;
    }

    @Override // a0a
    public final or4 q(or4 or4Var) {
        ot3 ot3Var;
        ot3 ot3Var2 = this.L;
        if (ot3Var2 == null) {
            ot3Var2 = or4Var.x;
        }
        if (ot3Var2 != null && (ot3Var = (ot3) this.K.get(ot3Var2.c)) != null) {
            ot3Var2 = ot3Var;
        }
        rk7 rk7Var = or4Var.m;
        rk7 rk7Var2 = null;
        if (rk7Var != null) {
            pk7[] pk7VarArr = rk7Var.a;
            int length = pk7VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                pk7 pk7Var = pk7VarArr[i2];
                if ((pk7Var instanceof vt8) && "com.apple.streaming.transportStreamTimestamp".equals(((vt8) pk7Var).b)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    pk7[] pk7VarArr2 = new pk7[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            pk7VarArr2[i < i2 ? i : i - 1] = pk7VarArr[i];
                        }
                        i++;
                    }
                    rk7Var2 = new rk7(pk7VarArr2);
                }
            }
            if (ot3Var2 == or4Var.x || rk7Var != or4Var.m) {
                nr4 a = or4Var.a();
                a.w = ot3Var2;
                a.l = rk7Var;
                or4Var = new or4(a);
            }
            return super.q(or4Var);
        }
        rk7Var = rk7Var2;
        if (ot3Var2 == or4Var.x) {
        }
        nr4 a2 = or4Var.a();
        a2.w = ot3Var2;
        a2.l = rk7Var;
        or4Var = new or4(a2);
        return super.q(or4Var);
    }
}
