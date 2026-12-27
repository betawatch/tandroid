// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class s3g {
    public static u31 a(int i, s31 s31Var, int i2) {
        int i3 = i2 & 2;
        s31 s31Var2 = s31.a;
        if (i3 != 0) {
            s31Var = s31Var2;
        }
        if (i == -2) {
            if (s31Var != s31Var2) {
                return new gx2(1, s31Var);
            }
            wh1.p.getClass();
            return new u31(vh1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? s31Var == s31Var2 ? new u31(i) : new gx2(i, s31Var) : new u31(ConnectionsManager.DEFAULT_DATACENTER_ID) : s31Var == s31Var2 ? new u31(0) : new gx2(1, s31Var);
        }
        if (s31Var == s31Var2) {
            return new gx2(1, s31.b);
        }
        po6.j("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
