// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ib1 implements ju4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ib1(jn7 jn7Var, in7 in7Var) {
        this.a = (byte) 1;
        this.b = jn7Var;
    }

    @Override // ju4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        jec jecVar = jec.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((a2) obj4).invoke((Throwable) obj);
                break;
            case 1:
                jn7 jn7Var = (jn7) obj4;
                jn7.h.set(jn7Var, null);
                jn7Var.f(null);
                break;
            default:
                ((f9a) obj4).b();
                break;
        }
        return jecVar;
    }

    public /* synthetic */ ib1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
