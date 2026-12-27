// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta6 implements gy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bt8 b;

    public /* synthetic */ ta6(bt8 bt8Var, byte b) {
        this.a = b;
        this.b = bt8Var;
    }

    @Override // gy2
    public final void accept(Object obj) {
        byte b = this.a;
        bt8 bt8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                bt8Var.h0(num);
                break;
            default:
                bt8Var.g0(num);
                break;
        }
    }
}
