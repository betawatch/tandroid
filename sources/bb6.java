// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bb6 implements oy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ft8 b;

    public /* synthetic */ bb6(ft8 ft8Var, byte b) {
        this.a = b;
        this.b = ft8Var;
    }

    @Override // oy2
    public final void accept(Object obj) {
        byte b = this.a;
        ft8 ft8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ft8Var.g0(num);
                break;
            default:
                ft8Var.f0(num);
                break;
        }
    }
}
