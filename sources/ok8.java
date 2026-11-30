// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ok8 extends kk8 {
    public final uq6 b;
    public final jba c;

    public ok8(jba jbaVar) {
        mp5 mp5Var;
        this.c = jbaVar;
        uq6 uq6Var = jbaVar.y;
        this.b = uq6Var;
        this.a.q0(hl.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = uq6Var.g;
        int i = uq6Var.C;
        if (str != null) {
            mp5Var = mp5.g(str);
        } else {
            String str2 = uq6Var.c;
            if (str2 != null) {
                mp5Var = mp5.g(str2);
            } else if (uq6Var.I == null) {
                imageReceiver.f();
                mp5Var = null;
            } else if (!uq6Var.b || uq6Var.d()) {
                StringBuilder l = jl9.l(i, "thumb://", ":");
                l.append(uq6Var.I);
                mp5Var = mp5.g(l.toString());
                imageReceiver.o0(uq6Var.J, uq6Var.K, true);
            } else {
                StringBuilder l2 = jl9.l(i, "vthumb://", ":");
                l2.append(uq6Var.I);
                mp5Var = mp5.g(l2.toString());
            }
        }
        mp5 mp5Var2 = mp5Var;
        if (mp5Var2 != null) {
            imageReceiver.d0(mp5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
