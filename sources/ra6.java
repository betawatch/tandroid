// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ra6 implements fy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bs8 b;

    public /* synthetic */ ra6(bs8 bs8Var, byte b) {
        this.a = b;
        this.b = bs8Var;
    }

    @Override // fy2
    public final void accept(Object obj) {
        byte b = this.a;
        bs8 bs8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                bs8Var.h0(num);
                break;
            default:
                bs8Var.g0(num);
                break;
        }
    }
}
