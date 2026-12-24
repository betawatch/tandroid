// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ee5 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dyc b;

    public /* synthetic */ ee5(dyc dycVar, byte b) {
        this.a = b;
        this.b = dycVar;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        dyc dycVar = this.b;
        switch (b) {
            case 0:
                dycVar.a((ye5) obj, (String) obj2);
                break;
            default:
                dycVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
