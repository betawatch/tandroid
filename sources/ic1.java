// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ic1 implements gw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ic1(gq7 gq7Var, fq7 fq7Var) {
        this.a = (byte) 1;
        this.b = gq7Var;
    }

    @Override // gw4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((a2) obj4).invoke((Throwable) obj);
                break;
            case 1:
                gq7 gq7Var = (gq7) obj4;
                gq7.h.set(gq7Var, null);
                gq7Var.f(null);
                break;
            default:
                ((fda) obj4).b();
                break;
        }
        return fjcVar;
    }

    public /* synthetic */ ic1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
