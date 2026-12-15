// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p46 implements fw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl8 b;

    public /* synthetic */ p46(bl8 bl8Var, byte b) {
        this.a = b;
        this.b = bl8Var;
    }

    @Override // fw2
    public final void accept(Object obj) {
        byte b = this.a;
        bl8 bl8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                bl8Var.g0(num);
                break;
            default:
                bl8Var.f0(num);
                break;
        }
    }
}
