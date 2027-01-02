// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sj8 extends pj8 {
    public final vp6 b;
    public final t6a c;

    public sj8(t6a t6aVar) {
        vo5 vo5Var;
        this.c = t6aVar;
        vp6 vp6Var = t6aVar.y;
        this.b = vp6Var;
        this.a.o0(pm.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.m0(0, 0, true);
        String str = vp6Var.g;
        int i = vp6Var.C;
        if (str != null) {
            vo5Var = vo5.g(str);
        } else {
            String str2 = vp6Var.c;
            if (str2 != null) {
                vo5Var = vo5.g(str2);
            } else if (vp6Var.I == null) {
                imageReceiver.f();
                vo5Var = null;
            } else if (!vp6Var.b || vp6Var.d()) {
                StringBuilder m = dja.m(i, "thumb://", ":");
                m.append(vp6Var.I);
                vo5Var = vo5.g(m.toString());
                imageReceiver.m0(vp6Var.J, vp6Var.K, true);
            } else {
                StringBuilder m2 = dja.m(i, "vthumb://", ":");
                m2.append(vp6Var.I);
                vo5Var = vo5.g(m2.toString());
            }
        }
        vo5 vo5Var2 = vo5Var;
        if (vo5Var2 != null) {
            imageReceiver.b0(vo5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
