// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class r45 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o04 b;
    public final /* synthetic */ int c;

    public /* synthetic */ r45(o04 o04Var, int i, byte b) {
        this.a = b;
        this.b = o04Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        o04 o04Var = this.b;
        switch (b) {
            case 0:
                xz6 xz6Var = ((t45) ((oh2) o04Var.f).d).d;
                if (xz6Var != null) {
                    xz6Var.j(i);
                    break;
                }
                break;
            default:
                xz6 xz6Var2 = ((t45) ((oh2) o04Var.f).d).d;
                if (xz6Var2 != null) {
                    xz6Var2.k(i);
                    break;
                }
                break;
        }
    }
}
