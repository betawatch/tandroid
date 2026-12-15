// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m46 implements fw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk8 b;

    public /* synthetic */ m46(yk8 yk8Var, byte b) {
        this.a = b;
        this.b = yk8Var;
    }

    @Override // fw2
    public final void accept(Object obj) {
        byte b = this.a;
        yk8 yk8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                yk8Var.g0(num);
                break;
            default:
                yk8Var.f0(num);
                break;
        }
    }
}
