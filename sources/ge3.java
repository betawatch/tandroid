// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
