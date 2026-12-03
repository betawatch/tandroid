// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ub1 implements bv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ub1(yn7 yn7Var, xn7 xn7Var) {
        this.a = (byte) 1;
        this.b = yn7Var;
    }

    @Override // bv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((a2) obj4).invoke((Throwable) obj);
                break;
            case 1:
                yn7 yn7Var = (yn7) obj4;
                yn7.h.set(yn7Var, null);
                yn7Var.f(null);
                break;
            default:
                ((u9a) obj4).b();
                break;
        }
        return ffcVar;
    }

    public /* synthetic */ ub1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
