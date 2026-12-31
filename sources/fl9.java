// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class fl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ fl9(om9 om9Var, int i, byte b) {
        this.a = b;
        this.b = om9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        om9 om9Var = this.b;
        switch (b) {
            case 0:
                om9Var.n4(i);
                break;
            case 1:
                om9Var.m4(i);
                break;
            case 2:
                om9Var.o4(i);
                break;
            default:
                om9Var.scrollBy(0, i);
                break;
        }
    }
}
