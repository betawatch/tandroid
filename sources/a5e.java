// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class a5e {
    public static i21 a(int i, g21 g21Var, int i2) {
        int i3 = i2 & 2;
        g21 g21Var2 = g21.a;
        if (i3 != 0) {
            g21Var = g21Var2;
        }
        if (i == -2) {
            if (g21Var != g21Var2) {
                return new uu2(1, g21Var);
            }
            ig1.p.getClass();
            return new i21(hg1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? g21Var == g21Var2 ? new i21(i) : new uu2(i, g21Var) : new i21(ConnectionsManager.DEFAULT_DATACENTER_ID) : g21Var == g21Var2 ? new i21(0) : new uu2(1, g21Var);
        }
        if (g21Var == g21Var2) {
            return new uu2(1, g21.b);
        }
        jh6.j("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
