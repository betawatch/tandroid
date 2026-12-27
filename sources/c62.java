// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e62 b;

    public /* synthetic */ c62(e62 e62Var, byte b) {
        this.a = b;
        this.b = e62Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e62 e62Var = this.b;
        switch (b) {
            case 0:
                if (e62Var.f != null) {
                    e62Var.w = uwb.k(new StringBuilder("+"), e62Var.f.phone, wm8.g());
                    e62Var.s = e62Var.f;
                    an.h3(new c62(e62Var, (byte) 1));
                    break;
                }
                break;
            default:
                e62Var.c.l(e62Var.w, false);
                break;
        }
    }
}
