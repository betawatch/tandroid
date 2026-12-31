// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ht5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jt5 b;
    public final /* synthetic */ e78 c;

    public /* synthetic */ ht5(jt5 jt5Var, e78 e78Var, byte b) {
        this.a = b;
        this.b = jt5Var;
        this.c = e78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e78 e78Var = this.c;
        jt5 jt5Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new ht5(jt5Var, e78Var, (byte) 1));
                break;
            default:
                jt5Var.i = e78Var.a;
                break;
        }
    }
}
