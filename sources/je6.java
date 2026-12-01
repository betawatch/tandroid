// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class je6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ue6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ je6(ue6 ue6Var, int i, byte b) {
        this.a = b;
        this.b = ue6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ue6 ue6Var = this.b;
        switch (b) {
            case 0:
                ue6Var.P = false;
                ue6Var.j(i);
                break;
            case 1:
                ue6Var.P = false;
                ue6Var.j(i);
                break;
            case 2:
                ue6Var.Z0(i, null, true, null);
                break;
            default:
                ue6Var.Z0(i, null, true, null);
                break;
        }
    }
}
