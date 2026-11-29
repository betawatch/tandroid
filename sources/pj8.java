// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pj8 extends lj8 {
    public final lq6 b;
    public final iaa c;

    public pj8(iaa iaaVar) {
        ep5 ep5Var;
        this.c = iaaVar;
        lq6 lq6Var = iaaVar.y;
        this.b = lq6Var;
        this.a.q0(hm.L(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = lq6Var.g;
        int i = lq6Var.C;
        if (str != null) {
            ep5Var = ep5.g(str);
        } else {
            String str2 = lq6Var.c;
            if (str2 != null) {
                ep5Var = ep5.g(str2);
            } else if (lq6Var.I == null) {
                imageReceiver.f();
                ep5Var = null;
            } else if (!lq6Var.b || lq6Var.d()) {
                StringBuilder m = mk9.m(i, "thumb://", ":");
                m.append(lq6Var.I);
                ep5Var = ep5.g(m.toString());
                imageReceiver.o0(lq6Var.J, lq6Var.K, true);
            } else {
                StringBuilder m2 = mk9.m(i, "vthumb://", ":");
                m2.append(lq6Var.I);
                ep5Var = ep5.g(m2.toString());
            }
        }
        ep5 ep5Var2 = ep5Var;
        if (ep5Var2 != null) {
            imageReceiver.d0(ep5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
