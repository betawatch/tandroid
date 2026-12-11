// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class t4e {
    public static i21 a(int i, g21 g21Var, int i2) {
        int i3 = i2 & 2;
        g21 g21Var2 = g21.a;
        if (i3 != 0) {
            g21Var = g21Var2;
        }
        if (i == -2) {
            if (g21Var != g21Var2) {
                return new tu2(1, g21Var);
            }
            gg1.p.getClass();
            return new i21(fg1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? g21Var == g21Var2 ? new i21(i) : new tu2(i, g21Var) : new i21(ConnectionsManager.DEFAULT_DATACENTER_ID) : g21Var == g21Var2 ? new i21(0) : new tu2(1, g21Var);
        }
        if (g21Var == g21Var2) {
            return new tu2(1, g21.b);
        }
        ih6.i("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
