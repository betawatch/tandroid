// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nv3 implements Runnable {
    public final boolean a;
    public final cz5 b;

    /* JADX WARN: Multi-variable type inference failed */
    public nv3(int i, cz5 cz5Var) {
        this.a = i;
        this.b = cz5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.run();
    }
}
