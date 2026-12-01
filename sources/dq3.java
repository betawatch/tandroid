// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class dq3 implements Runnable {
    public final boolean a;
    public final wp5 b;

    /* JADX WARN: Multi-variable type inference failed */
    public dq3(int i, wp5 wp5Var) {
        this.a = i;
        this.b = wp5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.run();
    }
}
