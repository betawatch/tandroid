// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class sd1 implements m15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sd1(sx7 sx7Var, rx7 rx7Var) {
        this.a = (byte) 1;
        this.b = sx7Var;
    }

    @Override // m15
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        rde rdeVar = rde.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((z1) obj4).invoke((Throwable) obj);
                break;
            case 1:
                sx7 sx7Var = (sx7) obj4;
                sx7.h.set(sx7Var, null);
                sx7Var.f(null);
                break;
            default:
                ((pma) obj4).b();
                break;
        }
        return rdeVar;
    }

    public /* synthetic */ sd1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
