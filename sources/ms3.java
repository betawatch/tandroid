// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ms3 implements Runnable {
    public final boolean a;
    public final mt5 b;

    /* JADX WARN: Multi-variable type inference failed */
    public ms3(int i, mt5 mt5Var) {
        this.a = i;
        this.b = mt5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.run();
    }
}
