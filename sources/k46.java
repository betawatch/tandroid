// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k46 implements fw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk8 b;

    public /* synthetic */ k46(vk8 vk8Var, byte b) {
        this.a = b;
        this.b = vk8Var;
    }

    @Override // fw2
    public final void accept(Object obj) {
        byte b = this.a;
        vk8 vk8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                vk8Var.g0(num);
                break;
            default:
                vk8Var.f0(num);
                break;
        }
    }
}
