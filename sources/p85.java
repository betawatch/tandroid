// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class p85 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vpc b;

    public /* synthetic */ p85(vpc vpcVar, byte b) {
        this.a = b;
        this.b = vpcVar;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        vpc vpcVar = this.b;
        switch (b) {
            case 0:
                vpcVar.a((j95) obj, (String) obj2);
                break;
            default:
                vpcVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
