// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
