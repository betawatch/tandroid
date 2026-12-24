// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class bi3 implements vzb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bi3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vzb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (ed7) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    vga.q(e);
                    return null;
                }
            case 1:
                return (yh3) obj;
            case 2:
                return (di3) obj;
            case 3:
                return (kj3) obj;
            case 4:
                return (ki3) obj;
            default:
                return (is9) obj;
        }
    }
}
