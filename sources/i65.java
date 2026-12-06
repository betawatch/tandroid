// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class i65 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fkc b;

    public /* synthetic */ i65(fkc fkcVar, byte b) {
        this.a = b;
        this.b = fkcVar;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                fkcVar.a((b75) obj, (String) obj2);
                break;
            default:
                fkcVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
