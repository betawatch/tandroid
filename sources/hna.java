// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hna implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oqa b;

    public /* synthetic */ hna(oqa oqaVar, byte b) {
        this.a = b;
        this.b = oqaVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        b4a b4aVar;
        byte b = this.a;
        oqa oqaVar = this.b;
        pdb pdbVar = (pdb) obj;
        switch (b) {
            case 0:
                oqaVar.getClass();
                b4aVar = new b4a(oqaVar, pdbVar, (byte) 20);
                break;
            default:
                int[] iArr = oqa.y2;
                b4aVar = new b4a(oqaVar, pdbVar, (byte) 20);
                break;
        }
        ul.f3(b4aVar, 100L);
    }
}
