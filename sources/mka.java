// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class mka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qla b;

    public /* synthetic */ mka(qla qlaVar, byte b) {
        this.a = b;
        this.b = qlaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qla qlaVar = this.b;
        switch (b) {
            case 0:
                qlaVar.r2 = true;
                wt4 wt4Var = qlaVar.p2;
                wt4Var.r.setText("");
                ul.G3(wt4Var.r);
                break;
            default:
                hl6 hl6Var = new hl6((byte) 24);
                if (!qlaVar.d) {
                    hl6Var.run();
                    break;
                } else {
                    wt4 wt4Var2 = qlaVar.p2;
                    if (wt4Var2 != null) {
                        ul.v1(wt4Var2.r);
                    }
                    ul.f3(hl6Var, 300L);
                    break;
                }
        }
    }
}
