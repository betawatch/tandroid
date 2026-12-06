// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class h4e {
    public static d21 a(int i, b21 b21Var, int i2) {
        int i3 = i2 & 2;
        b21 b21Var2 = b21.a;
        if (i3 != 0) {
            b21Var = b21Var2;
        }
        if (i == -2) {
            if (b21Var != b21Var2) {
                return new pu2(1, b21Var);
            }
            eg1.p.getClass();
            return new d21(dg1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? b21Var == b21Var2 ? new d21(i) : new pu2(i, b21Var) : new d21(ConnectionsManager.DEFAULT_DATACENTER_ID) : b21Var == b21Var2 ? new d21(0) : new pu2(1, b21Var);
        }
        if (b21Var == b21Var2) {
            return new pu2(1, b21.b);
        }
        eg6.i("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
