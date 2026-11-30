// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b45 implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ggc b;

    public /* synthetic */ b45(ggc ggcVar, byte b) {
        this.a = b;
        this.b = ggcVar;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ggc ggcVar = this.b;
        switch (b) {
            case 0:
                ggcVar.a((u45) obj, (String) obj2);
                break;
            default:
                ggcVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
