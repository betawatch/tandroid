// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h97 extends kq {
    public final /* synthetic */ l97 c;

    public h97(l97 l97Var) {
        this.c = l97Var;
    }

    @Override // kq
    public final int i(int i) {
        l97 l97Var = this.c;
        d97 d97Var = l97Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = d97Var.J(i2);
        if (J instanceof e4c) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (d97Var.I() != null || d97Var.Y != null) {
            i = i2;
        }
        g97 g97Var = l97Var.d;
        g97Var.z1();
        return g97Var.R.get(i);
    }
}
