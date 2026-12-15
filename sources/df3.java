// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class df3 implements npb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ df3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // npb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (y57) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    jja.l(e);
                    return null;
                }
            case 1:
                return (af3) obj;
            case 2:
                return (hg3) obj;
            case 3:
                return (kf3) obj;
            default:
                return (l0a) obj;
        }
    }
}
