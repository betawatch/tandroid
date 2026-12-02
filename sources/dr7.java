// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                ol.g(str);
                b41.b0(gr7Var.a).i(pf6.M0(2131742838, null)).j();
                break;
            case 1:
                gr7Var.getClass();
                wz9Var.dismiss();
                ol.g("@".concat(str));
                b41.b0(gr7Var.a).i(pf6.M0(2131743306, null)).j();
                break;
            case 2:
                wz9Var.dismiss();
                ol.g(str);
                b41.b0(gr7Var.a).i(pf6.M0(2131752526, null)).j();
                break;
            default:
                wz9Var.dismiss();
                ol.g(str);
                b41.b0(gr7Var.a).i(pf6.M0(2131746049, null)).j();
                break;
        }
    }
}
