// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h42 b;

    public /* synthetic */ f42(h42 h42Var, byte b) {
        this.a = b;
        this.b = h42Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h42 h42Var = this.b;
        switch (b) {
            case 0:
                if (h42Var.f != null) {
                    h42Var.w = m0c.k(new StringBuilder("+"), h42Var.f.phone, mh8.g());
                    h42Var.s = h42Var.f;
                    bm.g3(new f42(h42Var, (byte) 1));
                    break;
                }
                break;
            default:
                h42Var.c.l(h42Var.w, false);
                break;
        }
    }
}
