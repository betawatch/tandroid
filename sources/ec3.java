// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ec3 implements fdb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ec3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fdb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (b17) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    d7a.q(e);
                    return null;
                }
            case 1:
                return (bc3) obj;
            case 2:
                return (gc3) obj;
            case 3:
                return (md3) obj;
            case 4:
                return (mc3) obj;
            default:
                return (mb9) obj;
        }
    }
}
