// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m62 b;

    public /* synthetic */ k62(m62 m62Var, byte b) {
        this.a = b;
        this.b = m62Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m62 m62Var = this.b;
        switch (b) {
            case 0:
                if (m62Var.f != null) {
                    m62Var.w = xyb.j(new StringBuilder("+"), m62Var.f.phone, ao8.g());
                    m62Var.s = m62Var.f;
                    cn.g3(new k62(m62Var, (byte) 1));
                    break;
                }
                break;
            default:
                m62Var.c.l(m62Var.w, false);
                break;
        }
    }
}
