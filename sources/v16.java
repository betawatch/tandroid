// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v16 implements lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jh8 b;

    public /* synthetic */ v16(jh8 jh8Var, byte b) {
        this.a = b;
        this.b = jh8Var;
    }

    @Override // lv2
    public final void accept(Object obj) {
        byte b = this.a;
        jh8 jh8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                jh8Var.o0(num);
                break;
            default:
                jh8Var.n0(num);
                break;
        }
    }
}
