// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class nd3 implements pkb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nd3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pkb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (x27) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    wka.k(e);
                    return null;
                }
            case 1:
                return (kd3) obj;
            case 2:
                return (se3) obj;
            case 3:
                return (ud3) obj;
            default:
                return (jw9) obj;
        }
    }
}
