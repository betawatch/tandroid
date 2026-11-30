// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class jyd {
    public static a11 a(int i, y01 y01Var, int i2) {
        int i3 = i2 & 2;
        y01 y01Var2 = y01.a;
        if (i3 != 0) {
            y01Var = y01Var2;
        }
        if (i == -2) {
            if (y01Var != y01Var2) {
                return new ys2(1, y01Var);
            }
            ze1.p.getClass();
            return new a11(ye1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? y01Var == y01Var2 ? new a11(i) : new ys2(i, y01Var) : new a11(ConnectionsManager.DEFAULT_DATACENTER_ID) : y01Var == y01Var2 ? new a11(0) : new ys2(1, y01Var);
        }
        if (y01Var == y01Var2) {
            return new ys2(1, y01.b);
        }
        kr5.i("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
