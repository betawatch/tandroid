// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class sh3 implements hyb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sh3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hyb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (ic7) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    pfa.r(e);
                    return null;
                }
            case 1:
                return (ph3) obj;
            case 2:
                return (uh3) obj;
            case 3:
                return (aj3) obj;
            case 4:
                return (ai3) obj;
            default:
                return (dr9) obj;
        }
    }
}
