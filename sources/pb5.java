// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pb5 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd5 b;

    public /* synthetic */ pb5(rd5 rd5Var, byte b) {
        this.a = b;
        this.b = rd5Var;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        rd5 rd5Var = this.b;
        g8d g8dVar = (g8d) obj;
        switch (b) {
            case 0:
                if (g8dVar != null) {
                    gg7.w1(rd5Var.m1.a).d4(g8dVar, false);
                } else {
                    rd5Var.getClass();
                }
                pm.h3(new ib5(rd5Var, (byte) 10));
                break;
            default:
                if (g8dVar != null) {
                    gg7.w1(rd5Var.m1.a).d4(g8dVar, false);
                    break;
                }
                break;
        }
    }
}
