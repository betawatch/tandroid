// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ic1 implements iw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ic1(jq7 jq7Var, iq7 iq7Var) {
        this.a = (byte) 1;
        this.b = jq7Var;
    }

    @Override // iw4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((a2) obj4).invoke((Throwable) obj);
                break;
            case 1:
                jq7 jq7Var = (jq7) obj4;
                jq7.h.set(jq7Var, null);
                jq7Var.f(null);
                break;
            default:
                ((ida) obj4).b();
                break;
        }
        return mjcVar;
    }

    public /* synthetic */ ic1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
