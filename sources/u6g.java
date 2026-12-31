// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class u6g implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v6g b;

    public /* synthetic */ u6g(v6g v6gVar, byte b) {
        this.a = b;
        this.b = v6gVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        v6g v6gVar = this.b;
        x6g x6gVar = (x6g) obj;
        switch (b) {
            case 0:
                v6gVar.l = null;
                v6gVar.i = true;
                edd eddVar = v6gVar.j;
                if (eddVar != null) {
                    x6g.o(eddVar);
                }
                v6gVar.j = x6gVar.c;
                v6gVar.c();
                break;
            default:
                v6gVar.l = null;
                v6gVar.i = true;
                edd eddVar2 = v6gVar.j;
                if (eddVar2 != null) {
                    x6g.o(eddVar2);
                }
                v6gVar.j = x6gVar.c;
                v6gVar.c();
                break;
        }
    }
}
