// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s15 b;

    public /* synthetic */ j15(s15 s15Var, byte b) {
        this.a = b;
        this.b = s15Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s15 s15Var = this.b;
        switch (b) {
            case 0:
                s15Var.n.setVisibility(8);
                break;
            case 1:
                if (!s15Var.B) {
                    s15Var.o.setVisibility(8);
                    break;
                }
                break;
            case 2:
                s15Var.b.presentFragment(new fbb());
                break;
            case 3:
                s15Var.b.presentFragment(new hub());
                break;
            case 4:
                if (!s15Var.A) {
                    s15Var.i.setVisibility(8);
                }
                s15Var.f.a.C0();
                break;
            default:
                s15Var.f();
                break;
        }
    }
}
