// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class h05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q05 b;

    public /* synthetic */ h05(q05 q05Var, byte b) {
        this.a = b;
        this.b = q05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q05 q05Var = this.b;
        switch (b) {
            case 0:
                q05Var.n.setVisibility(8);
                break;
            case 1:
                if (!q05Var.B) {
                    q05Var.o.setVisibility(8);
                    break;
                }
                break;
            case 2:
                q05Var.b.presentFragment(new t7b());
                break;
            case 3:
                q05Var.b.presentFragment(new cqb());
                break;
            case 4:
                if (!q05Var.A) {
                    q05Var.i.setVisibility(8);
                }
                q05Var.f.a.A0();
                break;
            default:
                q05Var.f();
                break;
        }
    }
}
