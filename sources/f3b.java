// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
