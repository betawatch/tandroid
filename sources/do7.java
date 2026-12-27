// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gy2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ do7(gy2 gy2Var, int i, byte b) {
        this.a = b;
        this.b = gy2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gy2 gy2Var = this.b;
        switch (b) {
            case 0:
                gy2Var.accept(Integer.valueOf(i));
                break;
            default:
                gy2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
