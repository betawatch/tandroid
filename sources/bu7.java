// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu7 b;
    public final /* synthetic */ m3a c;
    public final /* synthetic */ String d;

    public /* synthetic */ bu7(eu7 eu7Var, m3a m3aVar, String str, byte b) {
        this.a = b;
        this.b = eu7Var;
        this.c = m3aVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        m3a m3aVar = this.c;
        eu7 eu7Var = this.b;
        switch (b) {
            case 0:
                m3aVar.dismiss();
                bm.g(str);
                m41.b0(eu7Var.a).i(ki6.M0(2131742754, null)).j();
                break;
            case 1:
                eu7Var.getClass();
                m3aVar.dismiss();
                bm.g("@".concat(str));
                m41.b0(eu7Var.a).i(ki6.M0(2131743223, null)).j();
                break;
            case 2:
                m3aVar.dismiss();
                bm.g(str);
                m41.b0(eu7Var.a).i(ki6.M0(2131752528, null)).j();
                break;
            default:
                m3aVar.dismiss();
                bm.g(str);
                m41.b0(eu7Var.a).i(ki6.M0(2131745977, null)).j();
                break;
        }
    }
}
