// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                    i42Var.w = utb.k(new StringBuilder("+"), i42Var.f.phone, fc8.g());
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
