// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class oy8 implements d79 {
    public final /* synthetic */ byte a = 1;
    public final d79 b;
    public final zd3 c;

    public oy8(zd3 zd3Var, d79 d79Var) {
        this.c = zd3Var;
        this.b = d79Var;
    }

    @Override // e79
    public final Object get() {
        byte b = this.a;
        zd3 zd3Var = this.c;
        d79 d79Var = this.b;
        switch (b) {
            case 0:
                return new ny8((Context) zd3Var.b, (acf) d79Var.get());
            default:
                return new zj9((dt) d79Var.get(), (jz2) zd3Var.b);
        }
    }

    public oy8(d79 d79Var, zd3 zd3Var) {
        this.b = d79Var;
        this.c = zd3Var;
    }
}
