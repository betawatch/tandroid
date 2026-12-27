// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ky9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ky9(uz9 uz9Var, int i, byte b) {
        this.a = b;
        this.b = uz9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        uz9 uz9Var = this.b;
        switch (b) {
            case 0:
                uz9Var.n4(i);
                break;
            case 1:
                uz9Var.m4(i);
                break;
            case 2:
                uz9Var.o4(i);
                break;
            default:
                uz9Var.scrollBy(0, i);
                break;
        }
    }
}
