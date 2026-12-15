// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class un1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ m3a c;
    public final /* synthetic */ String d;

    public /* synthetic */ un1(gw1 gw1Var, m3a m3aVar, String str, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = m3aVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        m3a m3aVar = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                m3aVar.dismiss();
                bm.g(str);
                m41.b0(gw1Var).i(ki6.M0(2131745977, null)).j();
                break;
            case 1:
                gw1Var.getClass();
                m3aVar.dismiss();
                bm.g(str);
                m41.b0(gw1Var).i(ki6.M0(2131742754, null)).j();
                break;
            case 2:
                m3aVar.dismiss();
                bm.g("@".concat(str));
                m41.b0(gw1Var).i(ki6.M0(2131743223, null)).j();
                break;
            default:
                m3aVar.dismiss();
                bm.g(str);
                m41.b0(gw1Var).i(ki6.M0(2131752528, null)).j();
                break;
        }
    }
}
