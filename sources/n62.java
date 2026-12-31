// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class n62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i72 b;
    public final /* synthetic */ int c;

    public /* synthetic */ n62(i72 i72Var, int i, byte b) {
        this.a = b;
        this.b = i72Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        i72 i72Var = this.b;
        switch (b) {
            case 0:
                i72Var.v0(i, null);
                break;
            case 1:
                i72Var.r0(i);
                break;
            default:
                i72Var.v0(i, null);
                break;
        }
    }
}
