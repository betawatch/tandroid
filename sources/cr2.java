// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cr2 extends er2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ gr2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cr2(gr2 gr2Var, byte b) {
        super(gr2Var);
        this.f = b;
        this.h = gr2Var;
    }

    @Override // er2
    public final Object a(int i) {
        byte b = this.f;
        gr2 gr2Var = this.h;
        switch (b) {
            case 0:
                return gr2Var.g(i);
            case 1:
                return new fr2(gr2Var, i);
            default:
                return gr2Var.l(i);
        }
    }
}
