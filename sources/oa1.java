// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oa1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qa1 b;

    public /* synthetic */ oa1(qa1 qa1Var, byte b) {
        this.a = b;
        this.b = qa1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qa1 qa1Var = this.b;
        switch (b) {
            case 0:
                qa1Var.x = false;
                qa1Var.c();
                break;
            default:
                qa1Var.a.setVisibility(4);
                break;
        }
    }
}
