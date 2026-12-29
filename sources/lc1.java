// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class lc1 implements nx4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lc1(tr7 tr7Var, sr7 sr7Var) {
        this.a = (byte) 1;
        this.b = tr7Var;
    }

    @Override // nx4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((z1) obj4).invoke((Throwable) obj);
                break;
            case 1:
                tr7 tr7Var = (tr7) obj4;
                tr7.h.set(tr7Var, null);
                tr7Var.f(null);
                break;
            default:
                ((hea) obj4).b();
                break;
        }
        return a8fVar;
    }

    public /* synthetic */ lc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
