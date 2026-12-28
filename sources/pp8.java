// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pp8 extends lp8 {
    public final uu6 b;
    public final ufa c;

    public pp8(ufa ufaVar) {
        yt5 yt5Var;
        this.c = ufaVar;
        uu6 uu6Var = ufaVar.y;
        this.b = uu6Var;
        this.a.o0(nm.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.m0(0, 0, true);
        String str = uu6Var.g;
        int i = uu6Var.C;
        if (str != null) {
            yt5Var = yt5.g(str);
        } else {
            String str2 = uu6Var.c;
            if (str2 != null) {
                yt5Var = yt5.g(str2);
            } else if (uu6Var.I == null) {
                imageReceiver.f();
                yt5Var = null;
            } else if (!uu6Var.b || uu6Var.d()) {
                StringBuilder m = emb.m(i, "thumb://", ":");
                m.append(uu6Var.I);
                yt5Var = yt5.g(m.toString());
                imageReceiver.m0(uu6Var.J, uu6Var.K, true);
            } else {
                StringBuilder m2 = emb.m(i, "vthumb://", ":");
                m2.append(uu6Var.I);
                yt5Var = yt5.g(m2.toString());
            }
        }
        yt5 yt5Var2 = yt5Var;
        if (yt5Var2 != null) {
            imageReceiver.b0(yt5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
