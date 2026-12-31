// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class od4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wd4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ od4(wd4 wd4Var, int i, byte b) {
        this.a = b;
        this.b = wd4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wd4 wd4Var = this.b;
        switch (b) {
            case 0:
                je4 je4Var = wd4Var.f0;
                if (je4Var != null) {
                    je4Var.b(wd4Var, i);
                }
                wd4Var.i();
                break;
            case 1:
                wd4Var.C0.add(Integer.valueOf(i));
                break;
            case 2:
                wd4Var.C0.remove(Integer.valueOf(i));
                break;
            default:
                wd4Var.C0.remove(Integer.valueOf(i));
                break;
        }
    }
}
