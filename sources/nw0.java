// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nw0 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw3 b;

    public /* synthetic */ nw0(jw3 jw3Var, byte b) {
        this.a = b;
        this.b = jw3Var;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        jw3 jw3Var = this.b;
        switch (b) {
            case 0:
                bm.w1(jw3Var);
                bm.g3((Runnable) obj, 80L);
                break;
            default:
                jw3Var.I(((Integer) obj).intValue());
                break;
        }
    }
}
