// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class m2e {
    public static x11 a(int i, v11 v11Var, int i2) {
        int i3 = i2 & 2;
        v11 v11Var2 = v11.a;
        if (i3 != 0) {
            v11Var = v11Var2;
        }
        if (i == -2) {
            if (v11Var != v11Var2) {
                return new ku2(1, v11Var);
            }
            yf1.p.getClass();
            return new x11(xf1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? v11Var == v11Var2 ? new x11(i) : new ku2(i, v11Var) : new x11(ConnectionsManager.DEFAULT_DATACENTER_ID) : v11Var == v11Var2 ? new x11(0) : new ku2(1, v11Var);
        }
        if (v11Var == v11Var2) {
            return new ku2(1, v11.b);
        }
        nf6.i("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
