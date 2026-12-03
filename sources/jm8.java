// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class jm8 extends fm8 {
    public final ms6 b;
    public final cda c;

    public jm8(cda cdaVar) {
        er5 er5Var;
        this.c = cdaVar;
        ms6 ms6Var = cdaVar.y;
        this.b = ms6Var;
        this.a.q0(pl.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = ms6Var.g;
        int i = ms6Var.C;
        if (str != null) {
            er5Var = er5.g(str);
        } else {
            String str2 = ms6Var.c;
            if (str2 != null) {
                er5Var = er5.g(str2);
            } else if (ms6Var.I == null) {
                imageReceiver.f();
                er5Var = null;
            } else if (!ms6Var.b || ms6Var.d()) {
                StringBuilder l = ep9.l(i, "thumb://", ":");
                l.append(ms6Var.I);
                er5Var = er5.g(l.toString());
                imageReceiver.o0(ms6Var.J, ms6Var.K, true);
            } else {
                StringBuilder l2 = ep9.l(i, "vthumb://", ":");
                l2.append(ms6Var.I);
                er5Var = er5.g(l2.toString());
            }
        }
        er5 er5Var2 = er5Var;
        if (er5Var2 != null) {
            imageReceiver.d0(er5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
