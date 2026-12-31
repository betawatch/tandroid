// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class p42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x42 b;
    public final /* synthetic */ gn5 c;

    public /* synthetic */ p42(x42 x42Var, gn5 gn5Var, byte b) {
        this.a = b;
        this.b = x42Var;
        this.c = gn5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gn5 gn5Var = this.c;
        x42 x42Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((hm2) gn5Var).B();
                } catch (Exception unused) {
                }
                pm.h3(new p42(x42Var, gn5Var, (byte) 1));
                break;
            default:
                x42Var.i0(gn5Var);
                break;
        }
    }
}
