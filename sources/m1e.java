// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class m1e {
    public static l11 a(int i, j11 j11Var, int i2) {
        int i3 = i2 & 2;
        j11 j11Var2 = j11.a;
        if (i3 != 0) {
            j11Var = j11Var2;
        }
        if (i == -2) {
            if (j11Var != j11Var2) {
                return new st2(1, j11Var);
            }
            lf1.p.getClass();
            return new l11(kf1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? j11Var == j11Var2 ? new l11(i) : new st2(i, j11Var) : new l11(ConnectionsManager.DEFAULT_DATACENTER_ID) : j11Var == j11Var2 ? new l11(0) : new st2(1, j11Var);
        }
        if (j11Var == j11Var2) {
            return new st2(1, j11.b);
        }
        ue6.j("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
