// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class e94 implements pe6, ew2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ e94(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // ew2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        fp8 fp8Var = (fp8) obj;
        switch (b) {
            case 1:
                fp8Var.c(f);
                break;
            default:
                fp8Var.R(f);
                break;
        }
    }

    @Override // pe6
    public final void invoke(Object obj) {
        ((so8) obj).q(this.b);
    }
}
