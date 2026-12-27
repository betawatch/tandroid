// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f62 b;

    public /* synthetic */ d62(f62 f62Var, byte b) {
        this.a = b;
        this.b = f62Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f62 f62Var = this.b;
        switch (b) {
            case 0:
                if (f62Var.f != null) {
                    f62Var.w = ayb.k(new StringBuilder("+"), f62Var.f.phone, wn8.g());
                    f62Var.s = f62Var.f;
                    an.h3(new d62(f62Var, (byte) 1));
                    break;
                }
                break;
            default:
                f62Var.c.l(f62Var.w, false);
                break;
        }
    }
}
