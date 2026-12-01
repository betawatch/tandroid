// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class tl8 extends pl8 {
    public final rr6 b;
    public final nca c;

    public tl8(nca ncaVar) {
        iq5 iq5Var;
        this.c = ncaVar;
        rr6 rr6Var = ncaVar.y;
        this.b = rr6Var;
        this.a.q0(gl.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = rr6Var.g;
        int i = rr6Var.C;
        if (str != null) {
            iq5Var = iq5.g(str);
        } else {
            String str2 = rr6Var.c;
            if (str2 != null) {
                iq5Var = iq5.g(str2);
            } else if (rr6Var.I == null) {
                imageReceiver.f();
                iq5Var = null;
            } else if (!rr6Var.b || rr6Var.d()) {
                StringBuilder l = nm9.l(i, "thumb://", ":");
                l.append(rr6Var.I);
                iq5Var = iq5.g(l.toString());
                imageReceiver.o0(rr6Var.J, rr6Var.K, true);
            } else {
                StringBuilder l2 = nm9.l(i, "vthumb://", ":");
                l2.append(rr6Var.I);
                iq5Var = iq5.g(l2.toString());
            }
        }
        iq5 iq5Var2 = iq5Var;
        if (iq5Var2 != null) {
            imageReceiver.d0(iq5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
