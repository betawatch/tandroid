// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ey8 extends ay8 {
    public final a27 b;
    public final dqa c;

    public ey8(dqa dqaVar) {
        xz5 xz5Var;
        this.c = dqaVar;
        a27 a27Var = dqaVar.y;
        this.b = a27Var;
        this.a.p0(cn.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.n0(0, 0, true);
        String str = a27Var.g;
        int i = a27Var.C;
        if (str != null) {
            xz5Var = xz5.g(str);
        } else {
            String str2 = a27Var.c;
            if (str2 != null) {
                xz5Var = xz5.g(str2);
            } else if (a27Var.I == null) {
                imageReceiver.f();
                xz5Var = null;
            } else if (!a27Var.b || a27Var.d()) {
                StringBuilder k = xyb.k(i, "thumb://", ":");
                k.append(a27Var.I);
                xz5Var = xz5.g(k.toString());
                imageReceiver.n0(a27Var.J, a27Var.K, true);
            } else {
                StringBuilder k2 = xyb.k(i, "vthumb://", ":");
                k2.append(a27Var.I);
                xz5Var = xz5.g(k2.toString());
            }
        }
        xz5 xz5Var2 = xz5Var;
        if (xz5Var2 != null) {
            imageReceiver.c0(xz5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
