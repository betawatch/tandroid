// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n46 implements fw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk8 b;

    public /* synthetic */ n46(zk8 zk8Var, byte b) {
        this.a = b;
        this.b = zk8Var;
    }

    @Override // fw2
    public final void accept(Object obj) {
        byte b = this.a;
        zk8 zk8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                zk8Var.g0(num);
                break;
            default:
                zk8Var.f0(num);
                break;
        }
    }
}
