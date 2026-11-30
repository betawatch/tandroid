// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class k33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s23 b;
    public final /* synthetic */ qw4 c;

    public /* synthetic */ k33(s23 s23Var, qw4 qw4Var, byte b) {
        this.a = b;
        this.b = s23Var;
        this.c = qw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        s23 s23Var = this.b;
        switch (b) {
            case 0:
                s23Var.a(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new pw4("No provider data returned", (byte) 2);
                }
                s23Var.a(obj);
                break;
            default:
                s23Var.a(obj);
                break;
        }
    }
}
