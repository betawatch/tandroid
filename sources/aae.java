// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class aae {
    public static f21 a(int i, d21 d21Var, int i2) {
        int i3 = i2 & 2;
        d21 d21Var2 = d21.a;
        if (i3 != 0) {
            d21Var = d21Var2;
        }
        if (i == -2) {
            if (d21Var != d21Var2) {
                return new dv2(1, d21Var);
            }
            hg1.p.getClass();
            return new f21(gg1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? d21Var == d21Var2 ? new f21(i) : new dv2(i, d21Var) : new f21(ConnectionsManager.DEFAULT_DATACENTER_ID) : d21Var == d21Var2 ? new f21(0) : new dv2(1, d21Var);
        }
        if (d21Var == d21Var2) {
            return new dv2(1, d21.b);
        }
        vi6.i("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
