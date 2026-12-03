// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr7 b;
    public final /* synthetic */ wz9 c;
    public final /* synthetic */ String d;

    public /* synthetic */ dr7(gr7 gr7Var, wz9 wz9Var, String str, byte b) {
        this.a = b;
        this.b = gr7Var;
        this.c = wz9Var;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        wz9 wz9Var = this.c;
        gr7 gr7Var = this.b;
        switch (b) {
            case 0:
                wz9Var.dismiss();
                pl.g(str);
                c41.b0(gr7Var.a).i(qf6.M0(2131742836, null)).j();
                break;
            case 1:
                gr7Var.getClass();
                wz9Var.dismiss();
                pl.g("@".concat(str));
                c41.b0(gr7Var.a).i(qf6.M0(2131743304, null)).j();
                break;
            case 2:
                wz9Var.dismiss();
                pl.g(str);
                c41.b0(gr7Var.a).i(qf6.M0(2131752526, null)).j();
                break;
            default:
                wz9Var.dismiss();
                pl.g(str);
                c41.b0(gr7Var.a).i(qf6.M0(2131746049, null)).j();
                break;
        }
    }
}
