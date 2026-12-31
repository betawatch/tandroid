// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class c32 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e32 b;

    public /* synthetic */ c32(e32 e32Var, byte b) {
        this.a = b;
        this.b = e32Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e32 e32Var = this.b;
        switch (b) {
            case 0:
                if (e32Var.f != null) {
                    e32Var.w = loa.m(new StringBuilder("+"), e32Var.f.phone, oc8.g());
                    e32Var.s = e32Var.f;
                    pm.h3(new c32(e32Var, (byte) 1));
                    break;
                }
                break;
            default:
                e32Var.c.l(e32Var.w, false);
                break;
        }
    }
}
