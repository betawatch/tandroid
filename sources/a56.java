// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a56 implements dw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sm8 b;

    public /* synthetic */ a56(sm8 sm8Var, byte b) {
        this.a = b;
        this.b = sm8Var;
    }

    @Override // dw2
    public final void accept(Object obj) {
        byte b = this.a;
        sm8 sm8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                sm8Var.h0(num);
                break;
            default:
                sm8Var.g0(num);
                break;
        }
    }
}
