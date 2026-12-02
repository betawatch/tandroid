// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b16 implements su2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug8 b;

    public /* synthetic */ b16(ug8 ug8Var, byte b) {
        this.a = b;
        this.b = ug8Var;
    }

    @Override // su2
    public final void accept(Object obj) {
        byte b = this.a;
        ug8 ug8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ug8Var.m0(num);
                break;
            default:
                ug8Var.l0(num);
                break;
        }
    }
}
