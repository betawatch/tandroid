// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class i2g {
    public static t31 a(int i, r31 r31Var, int i2) {
        int i3 = i2 & 2;
        r31 r31Var2 = r31.a;
        if (i3 != 0) {
            r31Var = r31Var2;
        }
        if (i == -2) {
            if (r31Var != r31Var2) {
                return new fx2(1, r31Var);
            }
            vh1.p.getClass();
            return new t31(uh1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? r31Var == r31Var2 ? new t31(i) : new fx2(i, r31Var) : new t31(ConnectionsManager.DEFAULT_DATACENTER_ID) : r31Var == r31Var2 ? new t31(0) : new fx2(1, r31Var);
        }
        if (r31Var == r31Var2) {
            return new fx2(1, r31.b);
        }
        no6.j("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
