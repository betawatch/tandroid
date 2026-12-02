// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
