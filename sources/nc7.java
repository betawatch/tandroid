// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class nc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uu2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ nc7(uu2 uu2Var, int i, byte b) {
        this.a = b;
        this.b = uu2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        uu2 uu2Var = this.b;
        switch (b) {
            case 0:
                uu2Var.accept(Integer.valueOf(i));
                break;
            default:
                uu2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
