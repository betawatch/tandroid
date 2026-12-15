// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class g94 implements re6, ew2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ g94(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // ew2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        ip8 ip8Var = (ip8) obj;
        switch (b) {
            case 1:
                ip8Var.c(f);
                break;
            default:
                ip8Var.R(f);
                break;
        }
    }

    @Override // re6
    public final void invoke(Object obj) {
        ((vo8) obj).q(this.b);
    }
}
