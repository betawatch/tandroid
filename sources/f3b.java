// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f3b implements upc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o6b b;

    public /* synthetic */ f3b(o6b o6bVar, byte b) {
        this.a = b;
        this.b = o6bVar;
    }

    @Override // upc
    public final Object run() {
        byte b = this.a;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                return o6bVar.j();
            default:
                if (o6bVar.I) {
                    return null;
                }
                return o6bVar.U0();
        }
    }
}
