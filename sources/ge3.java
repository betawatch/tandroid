// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ge3 implements ilb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ge3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ilb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (r37) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    cqa.k(e);
                    return null;
                }
            case 1:
                return (de3) obj;
            case 2:
                return (lf3) obj;
            case 3:
                return (ne3) obj;
            default:
                return (yw9) obj;
        }
    }
}
