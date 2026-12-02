// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                    i42Var.w = utb.k(new StringBuilder("+"), i42Var.f.phone, fc8.f());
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
