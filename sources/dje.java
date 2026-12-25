// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class dje {
    public static y31 a(int i, w31 w31Var, int i2) {
        int i3 = i2 & 2;
        w31 w31Var2 = w31.a;
        if (i3 != 0) {
            w31Var = w31Var2;
        }
        if (i == -2) {
            if (w31Var != w31Var2) {
                return new mx2(1, w31Var);
            }
            ai1.p.getClass();
            return new y31(zh1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? w31Var == w31Var2 ? new y31(i) : new mx2(i, w31Var) : new y31(ConnectionsManager.DEFAULT_DATACENTER_ID) : w31Var == w31Var2 ? new y31(0) : new mx2(1, w31Var);
        }
        if (w31Var == w31Var2) {
            return new mx2(1, w31.b);
        }
        to6.k("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
