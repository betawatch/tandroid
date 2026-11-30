// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class j0e {
    public static a11 a(int i, y01 y01Var, int i2) {
        int i3 = i2 & 2;
        y01 y01Var2 = y01.a;
        if (i3 != 0) {
            y01Var = y01Var2;
        }
        if (i == -2) {
            if (y01Var != y01Var2) {
                return new zs2(1, y01Var);
            }
            ze1.p.getClass();
            return new a11(ye1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? y01Var == y01Var2 ? new a11(i) : new zs2(i, y01Var) : new a11(ConnectionsManager.DEFAULT_DATACENTER_ID) : y01Var == y01Var2 ? new a11(0) : new zs2(1, y01Var);
        }
        if (y01Var == y01Var2) {
            return new zs2(1, y01.b);
        }
        wd6.i("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
