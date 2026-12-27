// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a71 b;

    public /* synthetic */ t61(a71 a71Var, byte b) {
        this.a = b;
        this.b = a71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a71 a71Var = this.b;
        switch (b) {
            case 0:
                a71Var.r0();
                break;
            case 1:
                a71Var.v0();
                break;
            default:
                t61 t61Var = a71Var.e;
                an.r(t61Var);
                an.i3(t61Var, 5000L);
                break;
        }
    }
}
