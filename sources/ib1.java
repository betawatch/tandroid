// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class ib1 implements iu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ib1(jn7 jn7Var, in7 in7Var) {
        this.a = (byte) 1;
        this.b = jn7Var;
    }

    @Override // iu4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        lec lecVar = lec.a;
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
                ((g9a) obj4).b();
                break;
        }
        return lecVar;
    }

    public /* synthetic */ ib1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
