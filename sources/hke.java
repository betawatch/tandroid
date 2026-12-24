// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class hke {
    public static a41 a(int i, y31 y31Var, int i2) {
        int i3 = i2 & 2;
        y31 y31Var2 = y31.a;
        if (i3 != 0) {
            y31Var = y31Var2;
        }
        if (i == -2) {
            if (y31Var != y31Var2) {
                return new ox2(1, y31Var);
            }
            ci1.p.getClass();
            return new a41(bi1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? y31Var == y31Var2 ? new a41(i) : new ox2(i, y31Var) : new a41(ConnectionsManager.DEFAULT_DATACENTER_ID) : y31Var == y31Var2 ? new a41(0) : new ox2(1, y31Var);
        }
        if (y31Var == y31Var2) {
            return new ox2(1, y31.b);
        }
        wo6.j("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
