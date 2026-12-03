// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class im8 extends em8 {
    public final ks6 b;
    public final bda c;

    public im8(bda bdaVar) {
        cr5 cr5Var;
        this.c = bdaVar;
        ks6 ks6Var = bdaVar.y;
        this.b = ks6Var;
        this.a.q0(ol.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = ks6Var.g;
        int i = ks6Var.C;
        if (str != null) {
            cr5Var = cr5.g(str);
        } else {
            String str2 = ks6Var.c;
            if (str2 != null) {
                cr5Var = cr5.g(str2);
            } else if (ks6Var.I == null) {
                imageReceiver.f();
                cr5Var = null;
            } else if (!ks6Var.b || ks6Var.d()) {
                StringBuilder m = cn9.m(i, "thumb://", ":");
                m.append(ks6Var.I);
                cr5Var = cr5.g(m.toString());
                imageReceiver.o0(ks6Var.J, ks6Var.K, true);
            } else {
                StringBuilder m2 = cn9.m(i, "vthumb://", ":");
                m2.append(ks6Var.I);
                cr5Var = cr5.g(m2.toString());
            }
        }
        cr5 cr5Var2 = cr5Var;
        if (cr5Var2 != null) {
            imageReceiver.d0(cr5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
