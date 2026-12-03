// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i42 b;

    public /* synthetic */ g42(i42 i42Var, byte b) {
        this.a = b;
        this.b = i42Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i42 i42Var = this.b;
        switch (b) {
            case 0:
                if (i42Var.f != null) {
                    i42Var.w = ttb.k(new StringBuilder("+"), i42Var.f.phone, ec8.g());
                    i42Var.s = i42Var.f;
                    ol.d3(new g42(i42Var, (byte) 1));
                    break;
                }
                break;
            default:
                i42Var.c.l(i42Var.w, false);
                break;
        }
    }
}
