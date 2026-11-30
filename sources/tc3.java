// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tc3 implements jjb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tc3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // jjb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (z17) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    qja.k(e);
                    return null;
                }
            case 1:
                return (qc3) obj;
            case 2:
                return (xd3) obj;
            case 3:
                return (ad3) obj;
            default:
                return (gv9) obj;
        }
    }
}
