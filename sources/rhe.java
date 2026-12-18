// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class rhe {
    public static a31 a(int i, y21 y21Var, int i2) {
        int i3 = i2 & 2;
        y21 y21Var2 = y21.a;
        if (i3 != 0) {
            y21Var = y21Var2;
        }
        if (i == -2) {
            if (y21Var != y21Var2) {
                return new lw2(1, y21Var);
            }
            eh1.p.getClass();
            return new a31(dh1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? y21Var == y21Var2 ? new a31(i) : new lw2(i, y21Var) : new a31(ConnectionsManager.DEFAULT_DATACENTER_ID) : y21Var == y21Var2 ? new a31(0) : new lw2(1, y21Var);
        }
        if (y21Var == y21Var2) {
            return new lw2(1, y21.b);
        }
        nn6.k("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
