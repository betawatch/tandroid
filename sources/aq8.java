// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class aq8 extends wp8 {
    public final wu6 b;
    public final sga c;

    public aq8(sga sgaVar) {
        vt5 vt5Var;
        this.c = sgaVar;
        wu6 wu6Var = sgaVar.y;
        this.b = wu6Var;
        this.a.q0(bm.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = wu6Var.g;
        int i = wu6Var.C;
        if (str != null) {
            vt5Var = vt5.g(str);
        } else {
            String str2 = wu6Var.c;
            if (str2 != null) {
                vt5Var = vt5.g(str2);
            } else if (wu6Var.I == null) {
                imageReceiver.f();
                vt5Var = null;
            } else if (!wu6Var.b || wu6Var.d()) {
                StringBuilder l = ss9.l(i, "thumb://", ":");
                l.append(wu6Var.I);
                vt5Var = vt5.g(l.toString());
                imageReceiver.o0(wu6Var.J, wu6Var.K, true);
            } else {
                StringBuilder l2 = ss9.l(i, "vthumb://", ":");
                l2.append(wu6Var.I);
                vt5Var = vt5.g(l2.toString());
            }
        }
        vt5 vt5Var2 = vt5Var;
        if (vt5Var2 != null) {
            imageReceiver.d0(vt5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
