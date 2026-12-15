// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ic1 implements lw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ic1(mq7 mq7Var, lq7 lq7Var) {
        this.a = (byte) 1;
        this.b = mq7Var;
    }

    @Override // lw4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((a2) obj4).invoke((Throwable) obj);
                break;
            case 1:
                mq7 mq7Var = (mq7) obj4;
                mq7.h.set(mq7Var, null);
                mq7Var.f(null);
                break;
            default:
                ((lda) obj4).b();
                break;
        }
        return qjcVar;
    }

    public /* synthetic */ ic1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
