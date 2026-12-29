// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class f84 implements d79 {
    public final /* synthetic */ byte a;
    public final zd3 b;

    public /* synthetic */ f84(zd3 zd3Var, byte b) {
        this.a = b;
        this.b = zd3Var;
    }

    @Override // e79
    public final Object get() {
        byte b = this.a;
        zd3 zd3Var = this.b;
        switch (b) {
            case 0:
                return new e84((f79) zd3Var.b);
            default:
                en4 en4Var = (en4) zd3Var.b;
                en4Var.getClass();
                vja vjaVar = vja.a;
                return vja.a(en4Var);
        }
    }
}
