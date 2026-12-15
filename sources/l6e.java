// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class l6e {
    public static i21 a(int i, g21 g21Var, int i2) {
        int i3 = i2 & 2;
        g21 g21Var2 = g21.a;
        if (i3 != 0) {
            g21Var = g21Var2;
        }
        if (i == -2) {
            if (g21Var != g21Var2) {
                return new fv2(1, g21Var);
            }
            kg1.p.getClass();
            return new i21(jg1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? g21Var == g21Var2 ? new i21(i) : new fv2(i, g21Var) : new i21(ConnectionsManager.DEFAULT_DATACENTER_ID) : g21Var == g21Var2 ? new i21(0) : new fv2(1, g21Var);
        }
        if (g21Var == g21Var2) {
            return new fv2(1, g21.b);
        }
        ei6.j("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
