// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b42 implements g42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qzc b;

    public /* synthetic */ b42(qzc qzcVar, byte b) {
        this.a = b;
        this.b = qzcVar;
    }

    @Override // g42
    public final String run() {
        sf8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        qzc qzcVar = this.b;
        switch (b) {
            case 0:
                g = sf8.g();
                sb = new StringBuilder("+");
                str = qzcVar.phone;
                break;
            default:
                g = sf8.g();
                sb = new StringBuilder("+");
                str = qzcVar.phone;
                break;
        }
        return emb.l(sb, str, g);
    }
}
