// default package

import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hj5 extends qs9 {
    public final Map K;
    public xr3 L;

    public hj5(qg2 qg2Var, fs3 fs3Var, cs3 cs3Var, Map map) {
        super(qg2Var, fs3Var, cs3Var);
        this.K = map;
    }

    @Override // qs9
    public final wo4 q(wo4 wo4Var) {
        xr3 xr3Var;
        xr3 xr3Var2 = this.L;
        if (xr3Var2 == null) {
            xr3Var2 = wo4Var.x;
        }
        if (xr3Var2 != null && (xr3Var = (xr3) this.K.get(xr3Var2.c)) != null) {
            xr3Var2 = xr3Var;
        }
        tg7 tg7Var = wo4Var.m;
        tg7 tg7Var2 = null;
        if (tg7Var != null) {
            rg7[] rg7VarArr = tg7Var.a;
            int length = rg7VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                rg7 rg7Var = rg7VarArr[i2];
                if ((rg7Var instanceof ep8) && "com.apple.streaming.transportStreamTimestamp".equals(((ep8) rg7Var).b)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    rg7[] rg7VarArr2 = new rg7[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            rg7VarArr2[i < i2 ? i : i - 1] = rg7VarArr[i];
                        }
                        i++;
                    }
                    tg7Var2 = new tg7(rg7VarArr2);
                }
            }
            if (xr3Var2 == wo4Var.x || tg7Var != wo4Var.m) {
                vo4 a = wo4Var.a();
                a.w = xr3Var2;
                a.l = tg7Var;
                wo4Var = new wo4(a);
            }
            return super.q(wo4Var);
        }
        tg7Var = tg7Var2;
        if (xr3Var2 == wo4Var.x) {
        }
        vo4 a2 = wo4Var.a();
        a2.w = xr3Var2;
        a2.l = tg7Var;
        wo4Var = new wo4(a2);
        return super.q(wo4Var);
    }
}
