// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class pd3 implements mib {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pd3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mib
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (r17) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    ou9.i(e);
                    return null;
                }
            case 1:
                return (md3) obj;
            case 2:
                return (ue3) obj;
            case 3:
                return (wd3) obj;
            default:
                return (hu9) obj;
        }
    }
}
