// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class th3 implements ozb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ th3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ozb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (wc7) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    oga.r(e);
                    return null;
                }
            case 1:
                return (qh3) obj;
            case 2:
                return (vh3) obj;
            case 3:
                return (bj3) obj;
            case 4:
                return (bi3) obj;
            default:
                return (cs9) obj;
        }
    }
}
