// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t96 implements lx2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sr8 b;

    public /* synthetic */ t96(sr8 sr8Var, byte b) {
        this.a = b;
        this.b = sr8Var;
    }

    @Override // lx2
    public final void accept(Object obj) {
        byte b = this.a;
        sr8 sr8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                sr8Var.g0(num);
                break;
            default:
                sr8Var.f0(num);
                break;
        }
    }
}
