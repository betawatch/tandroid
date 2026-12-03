// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ wz9 c;
    public final /* synthetic */ String d;

    public /* synthetic */ nn1(bw1 bw1Var, wz9 wz9Var, String str, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = wz9Var;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        wz9 wz9Var = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                wz9Var.dismiss();
                ol.g(str);
                b41.b0(bw1Var).i(pf6.M0(2131746049, null)).j();
                break;
            case 1:
                bw1Var.getClass();
                wz9Var.dismiss();
                ol.g(str);
                b41.b0(bw1Var).i(pf6.M0(2131742838, null)).j();
                break;
            case 2:
                wz9Var.dismiss();
                ol.g(str);
                b41.b0(bw1Var).i(pf6.M0(2131752526, null)).j();
                break;
            default:
                wz9Var.dismiss();
                ol.g("@".concat(str));
                b41.b0(bw1Var).i(pf6.M0(2131743306, null)).j();
                break;
        }
    }
}
