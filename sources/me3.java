// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class me3 implements dnb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ me3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // dnb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (i47) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    dma.k(e);
                    return null;
                }
            case 1:
                return (je3) obj;
            case 2:
                return (rf3) obj;
            case 3:
                return (te3) obj;
            default:
                return (ry9) obj;
        }
    }
}
