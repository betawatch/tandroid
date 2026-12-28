// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class kc1 implements mx4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kc1(oq7 oq7Var, nq7 nq7Var) {
        this.a = (byte) 1;
        this.b = oq7Var;
    }

    @Override // mx4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((z1) obj4).invoke((Throwable) obj);
                break;
            case 1:
                oq7 oq7Var = (oq7) obj4;
                oq7.h.set(oq7Var, null);
                oq7Var.f(null);
                break;
            default:
                ((nca) obj4).b();
                break;
        }
        return j4fVar;
    }

    public /* synthetic */ kc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
