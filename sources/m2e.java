// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class m2e {
    public static y11 a(int i, w11 w11Var, int i2) {
        int i3 = i2 & 2;
        w11 w11Var2 = w11.a;
        if (i3 != 0) {
            w11Var = w11Var2;
        }
        if (i == -2) {
            if (w11Var != w11Var2) {
                return new lu2(1, w11Var);
            }
            zf1.p.getClass();
            return new y11(yf1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? w11Var == w11Var2 ? new y11(i) : new lu2(i, w11Var) : new y11(ConnectionsManager.DEFAULT_DATACENTER_ID) : w11Var == w11Var2 ? new y11(0) : new lu2(1, w11Var);
        }
        if (w11Var == w11Var2) {
            return new lu2(1, w11.b);
        }
        pf6.i("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
